package com.coders.nextlearningplatform.dto;

public class BookReqDto {
private long studentid;
private long bookid;

public BookReqDto() {
	super();
}
public BookReqDto(long studentid, long bookid) {
	super();
	this.studentid = studentid;
	this.bookid = bookid;
}
public long getStudentid() {
	return studentid;
}
public void setStudentid(long studentid) {
	this.studentid = studentid;
}
public long getBookid() {
	return bookid;
}
public void setBookid(long bookid) {
	this.bookid = bookid;
}

}
