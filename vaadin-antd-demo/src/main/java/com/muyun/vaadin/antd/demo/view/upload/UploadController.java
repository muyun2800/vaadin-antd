package com.muyun.vaadin.antd.demo.view.upload;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/**
 * UploadController
 *
 * @author muyun
 **/

@RestController
@Slf4j
public class UploadController {

    File uploadDir = new File("D:/upload");


    @PostMapping("/api/upload")
    public Map<String, Object> handleFileUpload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Map.of("msg", "Please select a file to upload.");
        }
        try {

            FileUtil.mkdir(uploadDir);
            //
            String localFileName = IdUtil.fastUUID() + "." + FileUtil.getSuffix(file.getOriginalFilename());
            File uploadedFile = new File(uploadDir, localFileName);
            log.info("uploadedFile = " + uploadedFile.getAbsolutePath());
            file.transferTo(uploadedFile);
            return Map.of("msg", "File uploaded successfully!",
                    "url", "http://localhost:8091/api/upload/getFile?fileId=" + localFileName);
        } catch (IOException e) {
            e.printStackTrace();
            return Map.of("msg", "File upload failed!");
        }
    }


    @GetMapping("/api/upload/getFile")
    public void getFile(@Param("id") String fileId, HttpServletResponse response) throws IOException {
        // fileId 检查，防止跨目录访问.  fileId示例： abdf1f09-601c-4507-92b3-b2c2ab8612a0.png
        if (!fileId.matches("^[a-zA-Z0-9\\-\\.]+$")) {
            throw new IOException("文件名不合法！");
        }
        File file = new File(uploadDir, fileId);
        if (!file.exists()) {
            throw new IOException("文件找不到!文件为：" + file.toString());
        }
        OutputStream outputStream = response.getOutputStream();
        try {
            byte[] bytes = FileUtils.readFileToByteArray(file);
            outputStream.write(bytes);
            outputStream.flush();
        } catch (IOException ex) {
            throw new IOException("写入下载输出流失败！");
        }
    }

}