package com.firstProject.journalApplication.utilJWT;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${secret-key}")
    private String SECRET_KEY; // This is our “password” for making and checking JWT tokens

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

        /*
            getBytes() method changes that password from text to numbers (because computers work with numbers)
            then hmacShaKeyFor() method turns those numbers into a special "key object" that the JWT library understands.
         */
    }

    public String extractUsername(String token) {
        Claims extraData = extractAllExtraData(token);
        return extraData.getSubject(); // extracts the username from the token
    }

    public Date extractExpiration(String token) {
        return extractAllExtraData(token).getExpiration(); // After extracting all the extra data from the payload, give me only the expiration time
    }

    private Claims extractAllExtraData(String token) {
        return Jwts.parser() // It is saying that “Okay, I’m ready to read and check a JWT token
                .verifyWith(getSigningKey()) // It tells the parser which secret key is used for verification. It will later check if the token’s signature was made with this key or not
                .build() // Finishes setting up the parser with all the configurations. (i.e. Like the key you gave it). Now we can use this parser object.
                .parseSignedClaims(token) // Takes our JWT string then Splits it into Header, Payload, and Signature & then Checks if the signature is valid using the key you provided or not. If valid then it converts the Payload into a Claims object containing your data
                .getPayload(); // It just gets the payload (i.e. Extra data) from the token. This is where all your custom data (like "username", "role", "email") lives.
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
        /*
            Q. What does before method do ?

            --> Ex. Suppose

            Token’s expiry date = 2025-08-14 at 3PM  & Current time is = 2025-08-14 7 Am

            Now,

                2025-08-14 3 Pm is before 2025-08-14 7 Am  =  not true (false) --> It is after 7 Am, therefore token not expired till now.

         */
    }

    public Boolean validateToken(String token) {
        return !isTokenExpired(token);
//        This function only returns a boolean value that whether the token is expired or not.
    }

    public String generateJwtToken(String userName){
        Map<String, Object> extraDataMap = new HashMap<>(); //  To send any kind of extra data inside the jwt token then with the help of this "extraDataMap" we can pass through it.
        /*
            In JWT every piece of extra information has a name like "roles", "email", "isAdmin" & these are always a text value therefore "String Type" is Ok.

            Q. Why another Type is Object? Why not String, Boolean, etc. ?

            --> 2nd Type is an Object Type rather than String, Boolean, Integer..., etc. because if we declare 2nd Type as String then we can pass only String value or else if we declare 2nd Type as Integer Type then we can pass only Integer values & we cannot send any-type of data.

            --> Since we want to pass any type of data (including String, Boolean, Integer..., etc.) as a result we need to declare the 2nd Type as an Object Type because it is a Generic Type & we cannot pass a primitive dataType to it, therefore if we defined 2nd Type as Object Type then Java converts that particular data into that Type called auto-boxing by using the wrapper classes for that particular data & creates an Object of that class. Therefore, it fits into Object Type & Java recognize these values automatically.

            (i.e. Suppose we have given 25 --> Java auto-boxing (Integer.valueOf(25) ) --> creates an Object of Integer wrapper class. So it is now Storing the reference of that Integer Object)

            --> Initially it is empty right now, because we don't want to pass anything.
         */
        return createJwtToken(extraDataMap, userName);
    }

    private String createJwtToken(Map<String, Object> extraDataMap, String username){
        return Jwts.builder() // What is a Builder method do ? --> It like we are saying "Ok Jwts Library let's build a jwt token"
                .claims(extraDataMap) // we put the extra information into the token's payload. In our case it's empty, but we could put data here.
                .subject(username) // Subject here means it says that: “This token belongs to this user only.”
                .header().empty().add("typ","JWT") // The header tells that what kind of token it is. empty() method clears any default header values first & then .add("typ","JWT") method tells that its “Type is JWT.
                .and() // This just means “go back to the main builder method” after setting the header.
                .issuedAt(new Date(System.currentTimeMillis())) // set at which time this particular jwt token is generated.
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // Sets an expiry time & this token will stop working after 1 hour.
                .signWith(getSigningKey()) // combine the Base64Encode(Header + "." + payload) with a particular Algorithm
                .compact(); // This .compact() method will packs everything into a one final string i.e. the actual JWT token. Now we can give it to the user.
    }
}
