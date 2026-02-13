package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class latestmodels {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	private String caption1;
	private String src1;
	private String alt1;
	private String subtitle1;
	private String description1;
	private String caption2;
	private String src2;
	private String alt2;
	private String subtitle2;
	private String description2;
	private String caption3;
	private String src3;
	private String alt3;
	private String subtitle3;
	private String description3;
	private String button;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getCaption1() {
		return caption1;
	}
	public void setCaption1(String caption1) {
		this.caption1 = caption1;
	}
	public String getSrc1() {
		return src1;
	}
	public void setSrc1(String src1) {
		this.src1 = src1;
	}
	public String getAlt1() {
		return alt1;
	}
	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}
	public String getSubtitle1() {
		return subtitle1;
	}
	public void setSubtitle1(String subtitle1) {
		this.subtitle1 = subtitle1;
	}
	public String getDescription1() {
		return description1;
	}
	public void setDescription1(String description1) {
		this.description1 = description1;
	}
	public String getCaption2() {
		return caption2;
	}
	public void setCaption2(String caption2) {
		this.caption2 = caption2;
	}
	public String getSrc2() {
		return src2;
	}
	public void setSrc2(String src2) {
		this.src2 = src2;
	}
	public String getAlt2() {
		return alt2;
	}
	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}
	public String getSubtitle2() {
		return subtitle2;
	}
	public void setSubtitle2(String subtitle2) {
		this.subtitle2 = subtitle2;
	}
	public String getDescription2() {
		return description2;
	}
	public void setDescription2(String description2) {
		this.description2 = description2;
	}
	public String getCaption3() {
		return caption3;
	}
	public void setCaption3(String caption3) {
		this.caption3 = caption3;
	}
	public String getSrc3() {
		return src3;
	}
	public void setSrc3(String src3) {
		this.src3 = src3;
	}
	public String getAlt3() {
		return alt3;
	}
	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}
	public String getSubtitle3() {
		return subtitle3;
	}
	public void setSubtitle3(String subtitle3) {
		this.subtitle3 = subtitle3;
	}
	public String getDescription3() {
		return description3;
	}
	public void setDescription3(String description3) {
		this.description3 = description3;
	}
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public latestmodels() {
		super();
		// TODO Auto-generated constructor stub
	}
	public latestmodels(Integer id, String title, String caption1, String src1, String alt1, String subtitle1,
			String description1, String caption2, String src2, String alt2, String subtitle2, String description2,
			String caption3, String src3, String alt3, String subtitle3, String description3, String button) {
		super();
		this.id = id;
		this.title = title;
		this.caption1 = caption1;
		this.src1 = src1;
		this.alt1 = alt1;
		this.subtitle1 = subtitle1;
		this.description1 = description1;
		this.caption2 = caption2;
		this.src2 = src2;
		this.alt2 = alt2;
		this.subtitle2 = subtitle2;
		this.description2 = description2;
		this.caption3 = caption3;
		this.src3 = src3;
		this.alt3 = alt3;
		this.subtitle3 = subtitle3;
		this.description3 = description3;
		this.button = button;
	}
	
	
	
	

}
