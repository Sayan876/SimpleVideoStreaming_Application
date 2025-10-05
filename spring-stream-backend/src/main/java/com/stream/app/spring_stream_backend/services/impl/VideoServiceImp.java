package com.stream.app.spring_stream_backend.services.impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.stream.app.spring_stream_backend.entities.Video;
import com.stream.app.spring_stream_backend.repository.VideoRepository;
import com.stream.app.spring_stream_backend.services.VideoService;

import jakarta.annotation.PostConstruct;
@Service
public class VideoServiceImp implements VideoService {
	@Value("${files.video}")
	String DIR;
	
	private VideoRepository videoRepository;
	
	
	
	public VideoServiceImp(VideoRepository videoRepository) {
		
		this.videoRepository = videoRepository;
	}

	@PostConstruct
	public void init() {
		File file = new File(DIR);
		
		if(!file.exists()) {
			file.mkdir();
			System.out.println("Folder has been creeated!");
		}else {
			System.out.println("Folder already created");
		}
	}

	@Override
	public Video save(Video video, MultipartFile file) {
		//Original filename 
		
		
		try {
			
			String filename = file.getOriginalFilename();
			String contentType = file.getContentType();
			InputStream inputStream = file.getInputStream();
			
			//Folder path:create
			
			String cleanFileName = StringUtils.cleanPath(filename);
			String cleanFolder = StringUtils.cleanPath(DIR);
			
			
			Path path = Paths.get(cleanFolder, cleanFileName);
			
			
			System.out.println(contentType);
			System.out.println(path);
			Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING);
			
			
			video.setContentType(contentType);
			video.setFilePath(path.toString());
			
			return videoRepository.save(video);
		}catch(IOException e) {
			e.printStackTrace();
			return null; 
		}
		
		
		// TODO Auto-generated method stub
		
		
		
		
	}

	@Override
	public Video get(String videoId) {
		// TODO Auto-generated method stub
		Video video = videoRepository.findById(videoId).orElseThrow(()-> new RuntimeException("video not found"));
		return video;
	}

	@Override
	public Video getByTitle(String title) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Video> getAll() {
		// TODO Auto-generated method stub
		return videoRepository.findAll();
	}

}
