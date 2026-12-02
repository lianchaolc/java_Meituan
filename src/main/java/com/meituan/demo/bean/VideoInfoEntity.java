package com.meituan.demo.bean;

import lombok.Data;
import java.io.Serializable;

/**
 * 视频信息实体类
 */
@Data
public class VideoInfoEntity implements Serializable {

    public VideoInfoEntity() {
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    @Override
    public String toString() {
        return "VideoInfoEntity{" +
                "videoNo='" + videoNo + '\'' +
                ", videoId='" + videoId + '\'' +
                ", videoName='" + videoName + '\'' +
                ", videoUrl='" + videoUrl + '\'' +
                ", videoInfo='" + videoInfo + '\'' +
                ", videoTest='" + videoTest + '\'' +
                '}';
    }

    public String getVideoNo() {
        return videoNo;
    }

    public void setVideoNo(String videoNo) {
        this.videoNo = videoNo;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getVideoName() {
        return videoName;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getVideoInfo() {
        return videoInfo;
    }

    public void setVideoInfo(String videoInfo) {
        this.videoInfo = videoInfo;
    }

    public String getVideoTest() {
        return videoTest;
    }

    public void setVideoTest(String videoTest) {
        this.videoTest = videoTest;
    }

    public VideoInfoEntity(String videoNo, String videoId, String videoName, String videoUrl, String videoInfo, String videoTest) {
        this.videoNo = videoNo;
        this.videoId = videoId;

        this.videoName = videoName;
        this.videoUrl = videoUrl;
        this.videoInfo = videoInfo;

        this.videoTest = videoTest;
    }

    private static final long serialVersionUID = 1L;

    /** 视频编号 */
    private String videoNo;

    /** 视频ID */
    private String videoId;

    /** 视频名称 */
    private String videoName;

    /** 视频地址 */
    private String videoUrl;

    /** 视频描述信息 */
    private String videoInfo;

    /** 测试字段 */
    private String videoTest;
}