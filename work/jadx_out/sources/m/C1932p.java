package m;

import android.content.ComponentName;
import android.content.Context;
import android.database.DataSetObservable;
import android.text.TextUtils;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: m.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1932p extends DataSetObservable {

    /* renamed from: i, reason: collision with root package name */
    public static final Object f22595i = new Object();

    /* renamed from: j, reason: collision with root package name */
    public static final HashMap f22596j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Object f22597a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f22598b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f22599c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Context f22600d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22601f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f22602h;

    public C1932p(Context context) {
        new HashMap();
        this.f22601f = 50;
        this.g = true;
        this.f22602h = true;
        this.f22600d = context.getApplicationContext();
        TextUtils.isEmpty("share_history.xml");
        this.e = "share_history.xml";
    }

    public static C1932p c(Context context) {
        C1932p c1932p;
        synchronized (f22595i) {
            try {
                HashMap hashMap = f22596j;
                c1932p = (C1932p) hashMap.get("share_history.xml");
                if (c1932p == null) {
                    c1932p = new C1932p(context);
                    hashMap.put("share_history.xml", c1932p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1932p;
    }

    public final void a() {
        synchronized (this.f22597a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x004e, code lost:
    
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0050, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a7, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00aa, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z5;
        int size;
        XmlPullParser newPullParser;
        boolean z6 = this.g;
        ArrayList arrayList = this.f22599c;
        if (z6 && this.f22602h) {
            String str = this.e;
            if (!TextUtils.isEmpty(str)) {
                this.g = false;
                try {
                    FileInputStream openFileInput = this.f22600d.openFileInput(str);
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(openFileInput, "UTF-8");
                        for (int i6 = 0; i6 != 1 && i6 != 2; i6 = newPullParser.next()) {
                        }
                    } catch (IOException unused) {
                    } catch (XmlPullParserException unused2) {
                    } catch (Throwable th) {
                        if (openFileInput != null) {
                            try {
                                openFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException | IOException unused4) {
                }
                if ("historical-records".equals(newPullParser.getName())) {
                    arrayList.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next != 1) {
                            if (next != 3 && next != 4) {
                                if ("historical-record".equals(newPullParser.getName())) {
                                    String attributeValue = newPullParser.getAttributeValue(null, "activity");
                                    arrayList.add(new C1930o(ComponentName.unflattenFromString(attributeValue), Long.parseLong(newPullParser.getAttributeValue(null, "time")), Float.parseFloat(newPullParser.getAttributeValue(null, "weight"))));
                                } else {
                                    throw new XmlPullParserException("Share records file not well-formed.");
                                }
                            }
                        }
                    }
                    z5 = true;
                    size = arrayList.size() - this.f22601f;
                    if (size > 0) {
                        this.f22602h = true;
                        for (int i7 = 0; i7 < size; i7++) {
                        }
                    }
                    if (!z5) {
                        notifyChanged();
                        return;
                    }
                    return;
                }
                throw new XmlPullParserException("Share records file does not start with historical-records tag.");
            }
        }
        z5 = false;
        size = arrayList.size() - this.f22601f;
        if (size > 0) {
        }
        if (!z5) {
        }
    }

    public final void d(int i6) {
        synchronized (this.f22597a) {
            try {
                b();
                if (this.f22598b.get(i6) == null) {
                    throw null;
                }
                throw new ClassCastException();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int e() {
        int size;
        synchronized (this.f22597a) {
            b();
            size = this.f22598b.size();
        }
        return size;
    }

    public final void f() {
        synchronized (this.f22597a) {
            try {
                b();
                if (!this.f22598b.isEmpty()) {
                    if (this.f22598b.get(0) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
