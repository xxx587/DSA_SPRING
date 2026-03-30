package net.datasa.web5.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 파일 업로드, 다운로드, 삭제
 */
@Service
@Slf4j
public class FileManager {

	// 서버에 저장하는 파일들의 절대경로 application.properties 에서 읽어옴
	@Value("${board.uploadPath}")
	String uploadPath;

	/**
	 * 파일을 저장하는 처리
	 * @param upload    저장할 파일 정보
	 */
	public void saveFile(MultipartFile upload) throws IOException {
		log.debug("파일 저장 절차를 시작합니다..");
		String originalFileName = upload.getOriginalFilename();
		// 디렉토리가 없으면 생성
		File directoryPath = new File(uploadPath);
		if (!directoryPath.isDirectory()) directoryPath.mkdirs();

		// 서버 컴퓨터에 저장할 파일명 생성 (중복되지 않도록)
		String dateString = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String uuidString = UUID.randomUUID().toString();
		String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
		String fileName = dateString + "_" + uuidString + extension;
		// 파일 저장될 위치 생성
		File filePath = new File(directoryPath + "/" + fileName);
		// 파일이 실제로 복사하고 저장되는 처리
		upload.transferTo(filePath);

		//오늘 날짜를 문자열로 변환
	}
}
