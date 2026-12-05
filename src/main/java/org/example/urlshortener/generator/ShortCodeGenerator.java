package org.example.urlshortener.generator;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;


@Component
public class ShortCodeGenerator
{
    private static final String CHARACTERS="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final  int CODE_LENGTH=6;
    private final SecureRandom secureRandom=new SecureRandom();

    public String generateCode()
    {
        StringBuilder code=new StringBuilder(CODE_LENGTH);

        for(int i=0;i<CODE_LENGTH;i++)
        {
            int index= secureRandom.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }
        return code.toString();

    }

}
