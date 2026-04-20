package com.smartlibrary.library.Controller;

import java.io.File;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UploadController {

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file) throws Exception {

        File dir = new File("uploads");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String path = "uploads/" + file.getOriginalFilename();
        file.transferTo(new File(path));

        return "Uploaded Successfully";
    }
}
