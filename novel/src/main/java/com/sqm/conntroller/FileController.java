package com.sqm.conntroller;

import cn.hutool.core.io.FileUtil;

import com.sqm.common.AuthAccess;
import com.sqm.entity.Result;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * 功能: 文件上传,下载
 * 作者: 沙琪马
 * 日期: 2024/6/2 20:48
 */

@RestController
@RequestMapping("/file")
public class FileController {
    private static final String ROOT_PATH = System.getProperty("user.dir") + File.separator + "files";

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename(); // 文件的原始名称
        String mainName = FileUtil.mainName(originalFilename); // 不包含文件后缀的名称
        String extName = FileUtil.extName(originalFilename);// 文件的后缀名 .png .txt

        if (!FileUtil.exist(ROOT_PATH)) { // 判断父级目录是否存在
            FileUtil.mkdir(ROOT_PATH); // 如果当前文件的父级目录不存在，就创建
        }
        if (FileUtil.exist(ROOT_PATH + "\\" + originalFilename)) { //如果当前上传的文件已经存在了，那么这个时候我就要重命名一个文件的名称
            originalFilename = System.currentTimeMillis() + "_" + mainName + "." + extName;

        }
        File saveFile = new File(ROOT_PATH+ "\\" + originalFilename);
        file.transferTo(saveFile); // 存储文件到本地的磁盘里面去
        String url = "http://"+ "localhost"+ ":" +"9099"+"/file/download/" + originalFilename;
        return Result.success(url); // 返回文件的连接,这个链接就是文件的下载地址，这个下载就是后台提供出来的
    }

    @AuthAccess
    @GetMapping("/download/{fileName}")
    public  void download(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        String filePath = ROOT_PATH + File.separator + fileName;
        if (!FileUtil.exist(filePath)){
            return;
        }
        byte[] bytes = FileUtil.readBytes(filePath);
        ServletOutputStream outputStream = response.getOutputStream();
        outputStream.write(bytes); // 数组是一个字节数组，也就是文件的字节流数组
        outputStream.flush(); // 刷新
        outputStream.close(); // 关闭文件流 不关闭会占用很大的服务器资源
    }
}
