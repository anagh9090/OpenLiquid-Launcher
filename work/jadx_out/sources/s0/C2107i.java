package s0;

import android.database.sqlite.SQLiteException;
import com.google.android.gms.ads.internal.util.G;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o.C1979f;
import x0.C2223c;
import x0.C2230j;

/* renamed from: s0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2107i {

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f23927m = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a, reason: collision with root package name */
    public final m f23928a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23929b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f23930c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f23931d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f23932f;
    public volatile C2230j g;

    /* renamed from: h, reason: collision with root package name */
    public final V0.b f23933h;

    /* renamed from: i, reason: collision with root package name */
    public final C1979f f23934i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f23935j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f23936k;

    /* renamed from: l, reason: collision with root package name */
    public final G f23937l;

    public C2107i(m mVar, HashMap hashMap, HashMap hashMap2, String... strArr) {
        String str;
        this.f23928a = mVar;
        this.f23929b = hashMap;
        this.f23933h = new V0.b(strArr.length);
        I4.d.d(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f23934i = new C1979f();
        this.f23935j = new Object();
        this.f23936k = new Object();
        this.f23930c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            String str2 = strArr[i6];
            Locale locale = Locale.US;
            I4.d.d(locale, "US");
            String lowerCase = str2.toLowerCase(locale);
            I4.d.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f23930c.put(lowerCase, Integer.valueOf(i6));
            String str3 = (String) this.f23929b.get(strArr[i6]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                I4.d.d(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i6] = lowerCase;
        }
        this.f23931d = strArr2;
        for (Map.Entry entry : this.f23929b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            I4.d.d(locale2, "US");
            String lowerCase2 = str4.toLowerCase(locale2);
            I4.d.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f23930c.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                I4.d.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f23930c;
                I4.d.e(linkedHashMap, "<this>");
                Object obj = linkedHashMap.get(lowerCase2);
                if (obj == null && !linkedHashMap.containsKey(lowerCase2)) {
                    throw new NoSuchElementException("Key " + ((Object) lowerCase2) + " is missing in the map.");
                }
                linkedHashMap.put(lowerCase3, obj);
            }
        }
        this.f23937l = new G(15, this);
    }

    public final boolean a() {
        boolean z5;
        C2223c c2223c = this.f23928a.f23955a;
        if (c2223c != null && c2223c.f24997k.isOpen()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (!this.f23932f) {
                this.f23928a.g().v();
            }
            if (this.f23932f) {
                return true;
            }
        }
        return false;
    }

    public final void b(C2223c c2223c, int i6) {
        c2223c.l("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i6 + ", 0)");
        String str = this.f23931d[i6];
        String[] strArr = f23927m;
        for (int i7 = 0; i7 < 3; i7++) {
            String str2 = strArr[i7];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + e2.e.x(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i6 + " AND invalidated = 0; END";
            I4.d.d(str3, "StringBuilder().apply(builderAction).toString()");
            c2223c.l(str3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0093 A[ExcHandler: SQLiteException | IllegalStateException -> 0x0093, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C2223c c2223c) {
        I4.d.e(c2223c, "database");
        if (!c2223c.y()) {
            try {
                ReentrantReadWriteLock.ReadLock readLock = this.f23928a.f23960h.readLock();
                I4.d.d(readLock, "readWriteLock.readLock()");
                readLock.lock();
                try {
                    synchronized (this.f23935j) {
                        int[] e = this.f23933h.e();
                        if (e != null) {
                            if (c2223c.z()) {
                                c2223c.c();
                            } else {
                                c2223c.a();
                            }
                            try {
                                int length = e.length;
                                int i6 = 0;
                                int i7 = 0;
                                while (i6 < length) {
                                    int i8 = e[i6];
                                    int i9 = i7 + 1;
                                    if (i8 != 1) {
                                        if (i8 == 2) {
                                            String str = this.f23931d[i7];
                                            String[] strArr = f23927m;
                                            for (int i10 = 0; i10 < 3; i10++) {
                                                String str2 = "DROP TRIGGER IF EXISTS " + e2.e.x(str, strArr[i10]);
                                                I4.d.d(str2, "StringBuilder().apply(builderAction).toString()");
                                                c2223c.l(str2);
                                            }
                                        }
                                    } else {
                                        b(c2223c, i7);
                                    }
                                    i6++;
                                    i7 = i9;
                                }
                                c2223c.C();
                                c2223c.j();
                            } catch (Throwable th) {
                                c2223c.j();
                                throw th;
                            }
                        }
                    }
                } finally {
                    readLock.unlock();
                }
            } catch (SQLiteException | IllegalStateException unused) {
            }
        }
    }
}
