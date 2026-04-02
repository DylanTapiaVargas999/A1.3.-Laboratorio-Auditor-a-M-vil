package com.sonyericsson.music.playlist.file;

import android.util.Xml;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;
/* loaded from: classes.dex */
public class XspfPlaylistPersister extends PlaylistPersister {
    private static final String TAG_LOCATION = "location";
    private static final String TAG_PLAYLIST = "playlist";
    private static final String TAG_TRACK = "track";
    private static final String TAG_TRACK_LIST = "trackList";

    @Override // com.sonyericsson.music.playlist.file.PlaylistPersister
    public void read(InputStream inputStream, List<Path> list) throws IOException {
        String nextText;
        FileSystem fileSystem = FileSystems.getDefault();
        try {
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setInput(inputStream, StandardCharsets.UTF_8.name());
            while (true) {
                int next = newPullParser.next();
                if (next == 1) {
                    return;
                }
                if (next == 2 && TAG_LOCATION.equals(newPullParser.getName()) && (nextText = newPullParser.nextText()) != null) {
                    list.add(fileSystem.getPath(nextText.replace('\\', '/'), new String[0]));
                }
            }
        } catch (XmlPullParserException e) {
            throw new IOException(e);
        }
    }

    @Override // com.sonyericsson.music.playlist.file.PlaylistPersister
    public void write(OutputStream outputStream, List<Path> list) throws IOException {
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(outputStream, StandardCharsets.UTF_8.name());
        newSerializer.startDocument(null, Boolean.TRUE);
        newSerializer.startTag(null, "playlist");
        newSerializer.startTag(null, TAG_TRACK_LIST);
        for (Path path : list) {
            newSerializer.startTag(null, "track");
            newSerializer.startTag(null, TAG_LOCATION);
            newSerializer.text(path.toString());
            newSerializer.endTag(null, TAG_LOCATION);
            newSerializer.endTag(null, "track");
        }
        newSerializer.endTag(null, TAG_TRACK_LIST);
        newSerializer.endTag(null, "playlist");
        newSerializer.endDocument();
    }
}
