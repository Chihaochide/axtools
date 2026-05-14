package com.ax.ai.axtools;

import com.ax.ai.axtools.tools.BCrypt;
import com.ax.ai.axtools.tools.JwtUtils;
import com.ax.ai.axtools.tools.Payload;
import com.ax.ai.axtools.tools.RsaUtils;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;

class AxToolsApplicationTests {

 /*   @Test
    void contextLoads() {

        String password = "xuanhe0119";
        String hashpw = BCrypt.hashpw(password, BCrypt.gensalt());

        System.out.println("hashpw = " + hashpw);

        boolean checkpw = BCrypt.checkpw(password, hashpw);
        System.out.println("checkpw = " + checkpw);

    }
    
    record User(String username, String password){};
    
    @Test
    void tokenTest() throws Exception {
        
        
        String publicKeyPath = ".\\rsa-key.pub";
        String privateKeyPath = ".\\rsa-key";
        RsaUtils.generateKey(publicKeyPath,privateKeyPath,"xuanhe0119",1024);
        
     
        
        

    }
    
    @Test
    void creatToken() throws Exception {
        // 创建token
        String publicKeyPath = ".\\rsa-key.pub";
        String privateKeyPath = ".\\rsa-key";
        User user = new User("Ax", "Xuanhe0119!");
        PrivateKey privateKey = RsaUtils.getPrivateKey(privateKeyPath);
        String token = JwtUtils.generateTokenExpireInMinutes(user, privateKey, 1);
        System.out.println("token = " + token);
    }
    
    @Test
    public void checkToken() throws Exception {
        String publicKeyPath = ".\\rsa-key.pub";
        String token =  "eyJhbGciOiJSUzI1NiJ9.eyJ1c2VyIjoie1widXNlcm5hbWVcIjpcIkF4XCIsXCJwYXNzd29yZFwiOlwiWHVhbmhlMDExOSFcIn0iLCJqdGkiOiJaREUyWldNMk5Ea3ROMlJpTUMwMFpHVmhMV0V3WVRVdE0yUXpZVFE0T1dJMFpUSmsiLCJleHAiOjE3Nzg3Njk1NDN9.U5uz8SbREAytt6UT_5hhtnqzQIqhbNnQcfz3Wr9qwbu7ulUtNQzC-Q9mNqbE1XY8tHwsPwnjx6H3XiJUMC-hevnf2Fd4uMD439_uTt3IjwHvrUwFgihQ5_7YnxEzQaKrx0XosboknJH5kfE_cchsJhvGxVxJ0wsHqWoY0tbIkJ-7nQt65y_SC3bEgoH3P5CV-tMmHyDufbLLcKpdCguEUb5Ip7XftOEB60Otq9jPD5-d80Nfw93dYA-xai03LbxiIyuQRorlaES10QVJ2iiZt32SuOmy_EfKdSIoYQlqr1ddbt46h4l5BFdqDICNdgOmC_dM-2_bsnyVH2TJYlGnuA";
        Payload<User> infoFromToken = JwtUtils.getInfoFromToken(token, RsaUtils.getPublicKey(publicKeyPath), User.class);
        User info = infoFromToken.getInfo();
        System.out.println("info = " + info);


    }*/

}
