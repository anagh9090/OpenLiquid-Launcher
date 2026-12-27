package com.google.android.gms.internal.ads;

import android.media.metrics.PlaybackMetrics;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: classes.dex */
public final class JD {

    /* renamed from: h, reason: collision with root package name */
    public static final Random f8854h = new Random();

    /* renamed from: d, reason: collision with root package name */
    public MD f8858d;

    /* renamed from: f, reason: collision with root package name */
    public String f8859f;

    /* renamed from: a, reason: collision with root package name */
    public final C0353Qd f8855a = new C0353Qd();

    /* renamed from: b, reason: collision with root package name */
    public final C0292Gd f8856b = new C0292Gd();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8857c = new HashMap();
    public AbstractC0519ce e = AbstractC0519ce.f11622a;
    public long g = -1;

    public final synchronized String a(AbstractC0519ce abstractC0519ce, C1389wF c1389wF) {
        return e(abstractC0519ce.n(c1389wF.f15144a, this.f8856b).f8333c, c1389wF).f8715a;
    }

    public final synchronized void b(DD dd) {
        MD md;
        try {
            String str = this.f8859f;
            if (str != null) {
                ID id = (ID) this.f8857c.get(str);
                if (id != null) {
                    f(id);
                } else {
                    throw null;
                }
            }
            Iterator it = this.f8857c.values().iterator();
            while (it.hasNext()) {
                ID id2 = (ID) it.next();
                it.remove();
                if (id2.e && (md = this.f8858d) != null) {
                    md.a(dd, id2.f8715a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:11:0x000f, B:13:0x0013, B:15:0x0021, B:18:0x002d, B:20:0x0033, B:22:0x003f, B:24:0x0045, B:27:0x0028, B:28:0x004f, B:30:0x005b, B:31:0x005f, B:33:0x0064, B:35:0x006a, B:37:0x007f, B:38:0x00a9, B:40:0x00ad, B:41:0x00af, B:43:0x00b9, B:45:0x00bd, B:47:0x00ca, B:52:0x00d1, B:54:0x00f0), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void c(DD dd) {
        PlaybackMetrics.Builder playerName;
        PlaybackMetrics.Builder playerVersion;
        long j6;
        try {
            if (this.f8858d != null) {
                if (!dd.f7614b.o()) {
                    C1389wF c1389wF = dd.f7616d;
                    if (c1389wF != null) {
                        ID id = (ID) this.f8857c.get(this.f8859f);
                        if (id != null) {
                            j6 = id.f8717c;
                            if (j6 != -1) {
                                if (c1389wF.f15147d >= j6) {
                                    ID id2 = (ID) this.f8857c.get(this.f8859f);
                                    if (id2 == null) {
                                        if (id2.f8717c != -1) {
                                            if (id2.f8716b == dd.f7615c) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        j6 = this.g + 1;
                        if (c1389wF.f15147d >= j6) {
                        }
                    }
                    ID e = e(dd.f7615c, dd.f7616d);
                    if (this.f8859f == null) {
                        this.f8859f = e.f8715a;
                    }
                    C1389wF c1389wF2 = dd.f7616d;
                    if (c1389wF2 != null && c1389wF2.b()) {
                        ID e4 = e(dd.f7615c, new C1389wF(c1389wF2.f15144a, c1389wF2.f15147d, c1389wF2.f15145b));
                        if (!e4.e) {
                            e4.e = true;
                            AbstractC0519ce abstractC0519ce = dd.f7614b;
                            C1389wF c1389wF3 = dd.f7616d;
                            abstractC0519ce.n(c1389wF3.f15144a, this.f8856b);
                            C0292Gd c0292Gd = this.f8856b;
                            c0292Gd.f8335f.a(dd.f7616d.f15145b).getClass();
                            Math.max(0L, AbstractC1230sp.x(0L) + AbstractC1230sp.x(0L));
                        }
                    }
                    if (!e.e) {
                        e.e = true;
                    }
                    if (e.f8715a.equals(this.f8859f) && !e.f8719f) {
                        e.f8719f = true;
                        MD md = this.f8858d;
                        String str = e.f8715a;
                        md.getClass();
                        C1389wF c1389wF4 = dd.f7616d;
                        if (c1389wF4 == null || !c1389wF4.b()) {
                            md.i();
                            md.f9318s = str;
                            playerName = LD.m().setPlayerName("AndroidXMedia3");
                            playerVersion = playerName.setPlayerVersion("1.4.0-alpha02");
                            md.f9319t = playerVersion;
                            md.k(dd.f7614b, dd.f7616d);
                        }
                        return;
                    }
                }
                return;
            }
            throw null;
        } finally {
        }
    }

    public final synchronized void d(DD dd, int i6) {
        try {
            if (this.f8858d != null) {
                Iterator it = this.f8857c.values().iterator();
                while (it.hasNext()) {
                    ID id = (ID) it.next();
                    if (id.a(dd)) {
                        it.remove();
                        if (id.e) {
                            if (id.f8715a.equals(this.f8859f)) {
                                f(id);
                            }
                            this.f8858d.a(dd, id.f8715a);
                        }
                    }
                }
                g(dd);
            } else {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r13 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ID e(int i6, C1389wF c1389wF) {
        long j6;
        long j7;
        long j8;
        HashMap hashMap = this.f8857c;
        long j9 = Long.MAX_VALUE;
        ID id = null;
        for (ID id2 : hashMap.values()) {
            if (id2.f8717c == -1 && i6 == id2.f8716b && c1389wF != null) {
                JD jd = id2.g;
                ID id3 = (ID) jd.f8857c.get(jd.f8859f);
                if (id3 != null) {
                    j8 = id3.f8717c;
                }
                j8 = 1 + jd.g;
                long j10 = c1389wF.f15147d;
                if (j10 >= j8) {
                    id2.f8717c = j10;
                }
            }
            C1389wF c1389wF2 = id2.f8718d;
            if (c1389wF == null) {
                if (i6 == id2.f8716b) {
                    j6 = -1;
                    j7 = id2.f8717c;
                    if (j7 != j6 && j7 >= j9) {
                        if (j7 == j9) {
                            int i7 = AbstractC1230sp.f14158a;
                            if (id.f8718d != null && c1389wF2 != null) {
                                id = id2;
                            }
                        }
                    } else {
                        id = id2;
                        j9 = j7;
                    }
                }
            } else {
                long j11 = c1389wF.f15147d;
                if (c1389wF2 == null) {
                    if (!c1389wF.b()) {
                        j6 = -1;
                        if (j11 == id2.f8717c) {
                            j7 = id2.f8717c;
                            if (j7 != j6) {
                            }
                            id = id2;
                            j9 = j7;
                        }
                    }
                } else {
                    j6 = -1;
                    if (j11 == c1389wF2.f15147d && c1389wF.f15145b == c1389wF2.f15145b && c1389wF.f15146c == c1389wF2.f15146c) {
                        j7 = id2.f8717c;
                        if (j7 != j6) {
                        }
                        id = id2;
                        j9 = j7;
                    }
                }
            }
        }
        if (id == null) {
            byte[] bArr = new byte[12];
            f8854h.nextBytes(bArr);
            String encodeToString = Base64.encodeToString(bArr, 10);
            ID id4 = new ID(this, encodeToString, i6, c1389wF);
            hashMap.put(encodeToString, id4);
            return id4;
        }
        return id;
    }

    public final void f(ID id) {
        long j6 = id.f8717c;
        if (j6 != -1) {
            this.g = j6;
        }
        this.f8859f = null;
    }

    public final void g(DD dd) {
        C1389wF c1389wF;
        boolean o5 = dd.f7614b.o();
        HashMap hashMap = this.f8857c;
        if (o5) {
            String str = this.f8859f;
            if (str != null) {
                ID id = (ID) hashMap.get(str);
                id.getClass();
                f(id);
                return;
            }
            return;
        }
        ID id2 = (ID) hashMap.get(this.f8859f);
        int i6 = dd.f7615c;
        C1389wF c1389wF2 = dd.f7616d;
        this.f8859f = e(i6, c1389wF2).f8715a;
        c(dd);
        if (c1389wF2 != null && c1389wF2.b()) {
            long j6 = c1389wF2.f15147d;
            if (id2 == null || id2.f8717c != j6 || (c1389wF = id2.f8718d) == null || c1389wF.f15145b != c1389wF2.f15145b || c1389wF.f15146c != c1389wF2.f15146c) {
                e(i6, new C1389wF(j6, c1389wF2.f15144a));
            }
        }
    }
}
