package com.sonyericsson.music.metadata.cloud.equator;

import com.sonyericsson.music.metadata.cloud.DriveFile;
import com.sonyericsson.music.metadata.cloud.db.CloudFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class Transform {
    static CloudFile toCloudFile(DriveFile driveFile) {
        return new CloudFile(-1, driveFile.mName, driveFile.mFileId, driveFile.mMimeType, driveFile.getParentsArray(), -1, -1, null);
    }

    public static ArrayList<CloudFile> toCloudFiles(List<DriveFile> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList<CloudFile> arrayList = new ArrayList<>(list.size());
        for (DriveFile driveFile : list) {
            arrayList.add(toCloudFile(driveFile));
        }
        return arrayList;
    }

    static DriveFile toDriveFile(CloudFile cloudFile) {
        DriveFile driveFile = new DriveFile();
        driveFile.mFileId = cloudFile.getFileId();
        driveFile.mName = cloudFile.getName();
        driveFile.mMimeType = cloudFile.getMimeType();
        driveFile.mParents = new ArrayList(Arrays.asList(cloudFile.getParents()));
        return driveFile;
    }

    public static ArrayList<DriveFile> toDriveFiles(List<CloudFile> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList<DriveFile> arrayList = new ArrayList<>(list.size());
        for (CloudFile cloudFile : list) {
            arrayList.add(toDriveFile(cloudFile));
        }
        return arrayList;
    }
}
