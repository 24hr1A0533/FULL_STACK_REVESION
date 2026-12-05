package com.example.museum.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="vehical")
public class MuseumEntity {

  @Id 
@GeneratedValue 
private Integer artifactId	;
private String artifactName	;
@Column(unique = true)
private String artifactCode	;
private String historicalPeriod	;
private String originCountry;
private String artifactCategory	;
private LocalDate acquisitionDate	;
private String estimatedValue	;

protected MuseumEntity() {
}

public MuseumEntity(Integer artifactId, String artifactName, String artifactCode, String historicalPeriod,
    String originCountry, String artifactCategory, LocalDate acquisitionDate, String estimatedValue) {
  this.artifactId = artifactId;
  this.artifactName = artifactName;
  this.artifactCode = artifactCode;
  this.historicalPeriod = historicalPeriod;
  this.originCountry = originCountry;
  this.artifactCategory = artifactCategory;
  this.acquisitionDate = acquisitionDate;
  this.estimatedValue = estimatedValue;
}
public Integer getArtifactId() {
  return artifactId;
}
public void setArtifactId(Integer artifactId) {
  this.artifactId = artifactId;
}
public String getArtifactName() {
  return artifactName;
}
public void setArtifactName(String artifactName) {
  this.artifactName = artifactName;
}
public String getArtifactCode() {
  return artifactCode;
}
public void setArtifactCode(String artifactCode) {
  this.artifactCode = artifactCode;
}
public String getHistoricalPeriod() {
  return historicalPeriod;
}
public void setHistoricalPeriod(String historicalPeriod) {
  this.historicalPeriod = historicalPeriod;
}
public String getOriginCountry() {
  return originCountry;
}
public void setOriginCountry(String originCountry) {
  this.originCountry = originCountry;
}
public String getArtifactCategory() {
  return artifactCategory;
}
public void setArtifactCategory(String artifactCategory) {
  this.artifactCategory = artifactCategory;
}
public LocalDate getAcquisitionDate() {
  return acquisitionDate;
}
public void setAcquisitionDate(LocalDate acquisitionDate) {
  this.acquisitionDate = acquisitionDate;
}
public String getEstimatedValue() {
  return estimatedValue;
}
public void setEstimatedValue(String estimatedValue) {
  this.estimatedValue = estimatedValue;
}



  
}
