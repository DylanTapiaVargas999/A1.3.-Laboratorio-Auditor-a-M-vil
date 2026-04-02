package b;

import android.util.Base64;
import android.util.Xml;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public Object f90a;

    /* renamed from: b  reason: collision with root package name */
    public Object f91b;

    /* renamed from: c  reason: collision with root package name */
    public Object f92c;

    /* renamed from: d  reason: collision with root package name */
    public Object f93d;

    /* renamed from: e  reason: collision with root package name */
    public Object f94e;

    public c(int i2) {
        if (i2 != 1) {
            this.f90a = new f();
            this.f91b = new f();
            this.f92c = new f();
            this.f93d = new f();
            this.f94e = new g[32];
        }
    }

    public final String a(int i2) {
        String str;
        String str2;
        String str3 = "";
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return null;
                    }
                    return (String) this.f93d;
                }
                return (String) this.f92c;
            } else if (((String) this.f90a) == null && ((String) this.f91b) == null) {
                return null;
            } else {
                StringBuilder sb = new StringBuilder();
                Object obj = this.f91b;
                if (((String) obj) == null) {
                    str2 = "";
                } else {
                    str2 = (String) obj;
                }
                sb.append(str2);
                sb.append(" ");
                Object obj2 = this.f90a;
                if (((String) obj2) != null && !((String) obj2).isEmpty()) {
                    str3 = ((String) this.f90a).substring(0, 1);
                }
                sb.append(str3);
                return sb.toString();
            }
        } else if (((String) this.f90a) == null && ((String) this.f91b) == null) {
            return null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            Object obj3 = this.f90a;
            if (((String) obj3) == null) {
                str = "";
            } else {
                str = (String) obj3;
            }
            sb2.append(str);
            sb2.append(" ");
            Object obj4 = this.f91b;
            if (((String) obj4) != null) {
                str3 = (String) obj4;
            }
            sb2.append(str3);
            return sb2.toString();
        }
    }

    public final void b(InputStream inputStream, String str, boolean z2) {
        boolean z3;
        boolean z4;
        boolean equals;
        boolean z5;
        boolean z6;
        this.f93d = null;
        this.f92c = null;
        this.f91b = null;
        this.f90a = null;
        this.f94e = null;
        int i2 = 3;
        try {
            if ("fb2".equals(str)) {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                newPullParser.setInput(inputStream, null);
                int eventType = newPullParser.getEventType();
                String str2 = null;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                for (int i3 = 1; eventType != i3; i3 = 1) {
                    String name = newPullParser.getName();
                    if (name != null) {
                        name = name.toLowerCase();
                    }
                    boolean z14 = z7;
                    if (newPullParser.getEventType() == i2) {
                        if ("title-info".equals(name)) {
                            if (z2 && str2 != null) {
                                z5 = z14;
                                z6 = false;
                                z8 = false;
                            }
                            return;
                        } else if ("author".equals(name)) {
                            z5 = z14;
                            z6 = false;
                            z9 = false;
                        } else if (name != null && name.contains("-name")) {
                            z5 = z14;
                            z6 = false;
                            z11 = false;
                            z12 = false;
                        } else if (!"book-title".equals(name)) {
                            if ("binary".equals(name)) {
                                z6 = false;
                                z5 = false;
                            } else {
                                if ("genre".equals(name)) {
                                    equals = z14;
                                    z13 = false;
                                    z5 = equals;
                                    z6 = false;
                                }
                                z6 = false;
                                z5 = z14;
                            }
                        } else {
                            z5 = z14;
                            z6 = false;
                            z10 = false;
                        }
                    } else {
                        if (newPullParser.getEventType() == 2) {
                            if (z8) {
                                if (z9) {
                                    if ("first-name".equals(name)) {
                                        z5 = z14;
                                        z6 = false;
                                        z11 = true;
                                    } else if ("last-name".equals(name)) {
                                        z5 = z14;
                                        z6 = false;
                                        z12 = true;
                                    }
                                } else {
                                    if ("image".equals(name)) {
                                        str2 = newPullParser.getAttributeValue(0);
                                        if (str2 != null) {
                                            str2 = str2.substring(1);
                                        }
                                    } else if ("book-title".equals(name)) {
                                        z10 = true;
                                    } else if ("author".equals(name)) {
                                        z9 = true;
                                    } else if ("genre".equals(name)) {
                                        z13 = true;
                                    }
                                    equals = z14;
                                    z5 = equals;
                                    z6 = false;
                                }
                            } else if ("title-info".equals(name)) {
                                z8 = true;
                                equals = z14;
                                z5 = equals;
                                z6 = false;
                            } else if ("binary".equals(name) && str2 != null) {
                                equals = str2.equals(newPullParser.getAttributeValue(null, "id"));
                                z5 = equals;
                                z6 = false;
                            }
                        } else if (newPullParser.getEventType() == 4) {
                            if (z10) {
                                this.f92c = newPullParser.getText();
                                z5 = z14;
                                z6 = false;
                                z10 = false;
                            } else if (z11) {
                                this.f90a = newPullParser.getText();
                            } else if (z12) {
                                this.f91b = newPullParser.getText();
                            } else if (z13) {
                                String text = newPullParser.getText();
                                if (text.startsWith("sf")) {
                                    this.f93d = "Science Fiction & Fantasy";
                                } else {
                                    if (!text.startsWith("det") && !text.startsWith("thriller")) {
                                        if (text.startsWith("prose")) {
                                            this.f93d = "Prose";
                                        } else if (text.startsWith("love")) {
                                            this.f93d = "Romance";
                                        } else if (text.startsWith("adv")) {
                                            this.f93d = "Adventure";
                                        } else if (text.startsWith("child")) {
                                            this.f93d = "Children's";
                                        } else if (text.startsWith("antique")) {
                                            this.f93d = "Antique literature";
                                        } else if (text.startsWith("sci")) {
                                            this.f93d = "Scientific-educational";
                                        } else if (text.startsWith("comp")) {
                                            this.f93d = "Computers & Internet";
                                        } else if (text.startsWith("ref")) {
                                            this.f93d = "Reference";
                                        } else if (text.startsWith("nonf")) {
                                            this.f93d = "Nonfiction";
                                        } else if (text.startsWith("religion")) {
                                            this.f93d = "Religion & Inspiration";
                                        } else if (text.startsWith("humor")) {
                                            this.f93d = "Humor";
                                        } else if (text.startsWith("home")) {
                                            this.f93d = "Home & Family";
                                        } else {
                                            this.f93d = text;
                                        }
                                    }
                                    this.f93d = "Detectives & Thrillers";
                                }
                            } else if (z14) {
                                this.f94e = Base64.decode(newPullParser.getText(), 0);
                                return;
                            }
                        }
                        z6 = false;
                        z5 = z14;
                    }
                    eventType = newPullParser.next();
                    z7 = z5;
                    i2 = 3;
                }
                return;
            }
            boolean z15 = false;
            if ("epub".equals(str)) {
                ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                boolean z16 = false;
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        String lowerCase = nextEntry.getName().toLowerCase();
                        if (lowerCase.endsWith(".opf")) {
                            XmlPullParser newPullParser2 = Xml.newPullParser();
                            newPullParser2.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            newPullParser2.setInput(zipInputStream, null);
                            boolean z17 = z15;
                            boolean z18 = z17;
                            boolean z19 = z18;
                            for (int eventType2 = newPullParser2.getEventType(); eventType2 != 1; eventType2 = newPullParser2.next()) {
                                String name2 = newPullParser2.getName();
                                if (name2 != null) {
                                    name2 = name2.toLowerCase();
                                }
                                if (newPullParser2.getEventType() == 3) {
                                    if ("metadata".equals(name2)) {
                                        break;
                                    }
                                } else if (newPullParser2.getEventType() == 2) {
                                    if (z17) {
                                        if ("title".equals(name2)) {
                                            z4 = z15;
                                            z3 = true;
                                        } else if ("creator".equals(name2)) {
                                            z3 = z15;
                                            z4 = true;
                                        }
                                        z19 = z4;
                                        z18 = z3;
                                    } else if ("metadata".equals(name2)) {
                                        z3 = z15;
                                        z4 = z3;
                                        z17 = true;
                                        z19 = z4;
                                        z18 = z3;
                                    }
                                } else {
                                    if (newPullParser2.getEventType() == 4) {
                                        if (z18) {
                                            this.f92c = newPullParser2.getText();
                                        } else if (z19) {
                                            this.f91b = newPullParser2.getText();
                                        }
                                    }
                                }
                                z3 = z15;
                                z4 = z3;
                                z19 = z4;
                                z18 = z3;
                            }
                            z16 = (z2 && ((byte[]) this.f94e) == null) ? true : true;
                            return;
                        }
                        if (((byte[]) this.f94e) == null && z2 && (("cover.jpg".equals(lowerCase) || "cover.jpeg".equals(lowerCase)) && nextEntry.getSize() < 819200)) {
                            this.f94e = new byte[(int) nextEntry.getSize()];
                            int i4 = 0;
                            do {
                                Object obj = this.f94e;
                                int read = zipInputStream.read((byte[]) obj, i4, ((byte[]) obj).length - i4);
                                if (read < 0) {
                                    break;
                                }
                                i4 += read;
                            } while (i4 < ((byte[]) this.f94e).length);
                            if (z16) {
                                return;
                            }
                        }
                        z15 = false;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
