package com.example.baitap2.configuration;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[] {};
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { AppConfiguration.class };
    }

    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

    // Cấu hình Multipart
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // Thư mục tạm lưu file upload
        String location = System.getProperty("java.io.tmpdir");
        long maxFileSize = 20 * 1024 * 1024; // 20MB
        long maxRequestSize = 25 * 1024 * 1024; // 25MB
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                location, maxFileSize, maxRequestSize, fileSizeThreshold
        );
        registration.setMultipartConfig(multipartConfig);
    }
}
