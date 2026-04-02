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
public class WplPlaylistPersister extends PlaylistPersister {
    private static final String ATTR_SRC = "src";
    private static final String TAG_BODY = "body";
    private static final String TAG_MEDIA = "media";
    private static final String TAG_SEQ = "seq";
    private static final String TAG_SMIL = "smil";

    @Override // com.sonyericsson.music.playlist.file.PlaylistPersister
    public void read(InputStream inputStream, List<Path> list) throws IOException {
        String attributeValue;
        FileSystem fileSystem = FileSystems.getDefault();
        try {
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setInput(inputStream, StandardCharsets.UTF_8.name());
            while (true) {
                int next = newPullParser.next();
                if (next == 1) {
                    return;
                }
                if (next == 2 && TAG_MEDIA.equals(newPullParser.getName()) && (attributeValue = newPullParser.getAttributeValue(null, ATTR_SRC)) != null) {
                    list.add(fileSystem.getPath(attributeValue.replace('\\', '/'), new String[0]));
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
        newSerializer.startTag(null, TAG_SMIL);
        newSerializer.startTag(null, TAG_BODY);
        newSerializer.startTag(null, TAG_SEQ);
        for (Path path : list) {
            newSerializer.startTag(null, TAG_MEDIA);
            newSerializer.attribute(null, ATTR_SRC, path.toString());
            newSerializer.endTag(null, TAG_MEDIA);
        }
        newSerializer.endTag(null, TAG_SEQ);
        newSerializer.endTag(null, TAG_BODY);
        newSerializer.endTag(null, TAG_SMIL);
        newSerializer.endDocument();
    }
}
