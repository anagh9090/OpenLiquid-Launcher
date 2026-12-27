package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class GF {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f8317a;

    /* renamed from: b, reason: collision with root package name */
    public final Cz f8318b;

    /* renamed from: c, reason: collision with root package name */
    public final Bt f8319c;

    /* renamed from: d, reason: collision with root package name */
    public final JF f8320d;
    public final C0585e0 e;
    public volatile boolean g;

    /* renamed from: i, reason: collision with root package name */
    public long f8323i;

    /* renamed from: j, reason: collision with root package name */
    public C1455xu f8324j;

    /* renamed from: k, reason: collision with root package name */
    public OF f8325k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8326l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ JF f8327m;

    /* renamed from: f, reason: collision with root package name */
    public final J f8321f = new Object();

    /* renamed from: h, reason: collision with root package name */
    public boolean f8322h = true;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.J, java.lang.Object] */
    public GF(JF jf, Uri uri, InterfaceC0447at interfaceC0447at, Bt bt, JF jf2, C0585e0 c0585e0) {
        this.f8327m = jf;
        this.f8317a = uri;
        this.f8318b = new Cz(interfaceC0447at);
        this.f8319c = bt;
        this.f8320d = jf2;
        this.e = c0585e0;
        C0994nF.f13242a.getAndIncrement();
        this.f8324j = b(0L);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:8|(2:10|11)|12|(5:14|15|16|17|(28:19|20|(2:130|131)(1:22)|23|(1:25)(1:129)|26|(1:28)(1:128)|29|(1:31)(1:127)|32|(4:34|35|36|(16:38|(1:40)|41|(1:118)(1:45)|46|(2:51|(1:53))|54|(1:56)|57|(1:(3:59|60|(6:62|63|1c5|71|(4:73|74|75|76)(1:78)|77)(2:87|88))(1:117))|(3:90|(1:92)|93)|94|95|96|98|(2:100|101)(1:102))(2:119|120))|126|(0)|41|(1:43)|118|46|(3:48|51|(0))|54|(0)|57|(2:(0)(0)|77)|(0)|94|95|96|98|(0)(0))(5:135|136|137|138|139))(1:148)|140|20|(0)(0)|23|(0)(0)|26|(0)(0)|29|(0)(0)|32|(0)|126|(0)|41|(0)|118|46|(0)|54|(0)|57|(2:(0)(0)|77)|(0)|94|95|96|98|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[LOOP:0: B:2:0x0004->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0212 A[EDGE_INSN: B:117:0x0212->B:89:0x0212 BREAK  A[LOOP:1: B:58:0x01bd->B:77:0x01bd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f6 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0112 A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0147 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0158 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0193 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a4 A[Catch: all -> 0x0178, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ac A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #11 {all -> 0x0178, blocks: (B:20:0x00a9, B:131:0x00b4, B:23:0x00c0, B:25:0x00ca, B:26:0x00d6, B:28:0x00e0, B:29:0x00ec, B:31:0x00f6, B:32:0x0108, B:34:0x0112, B:36:0x0118, B:40:0x0147, B:41:0x014e, B:43:0x0158, B:45:0x015c, B:46:0x017c, B:48:0x0193, B:51:0x019c, B:53:0x01a4, B:54:0x01a8, B:56:0x01ac, B:120:0x0122, B:123:0x0138, B:139:0x007c, B:143:0x0095), top: B:130:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j6;
        boolean z5;
        int i6;
        List list;
        String str;
        List list2;
        String str2;
        List list3;
        String str3;
        List list4;
        boolean z6;
        List list5;
        int i7;
        InterfaceC0447at interfaceC0447at;
        G0 g02;
        InterfaceC0447at interfaceC0447at2;
        int i8;
        F f6;
        F f7;
        int i9;
        int i10;
        int i11;
        while (!this.g) {
            int i12 = 0;
            try {
                long j7 = this.f8321f.f8804k;
                C1455xu b2 = b(j7);
                this.f8324j = b2;
                long d6 = this.f8318b.d(b2);
                if (this.g) {
                    Bt bt = this.f8319c;
                    if (bt.b() != -1) {
                        this.f8321f.f8804k = bt.b();
                    }
                    try {
                        this.f8318b.j();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (d6 != -1) {
                    d6 += j7;
                    JF jf = this.f8327m;
                    jf.f8898w.post(new EF(jf, 0));
                }
                long j8 = d6;
                JF jf2 = this.f8327m;
                Map a6 = this.f8318b.f7571k.a();
                List list6 = (List) a6.get("icy-br");
                if (list6 != null) {
                    String str4 = (String) list6.get(0);
                    try {
                        i11 = Integer.parseInt(str4) * 1000;
                    } catch (NumberFormatException unused2) {
                        j6 = -1;
                        i11 = -1;
                    }
                    if (i11 > 0) {
                        j6 = -1;
                        i6 = i11;
                        z5 = true;
                        list = (List) a6.get("icy-genre");
                        G0 g03 = null;
                        if (list != null) {
                            try {
                                str = (String) list.get(0);
                                z5 = true;
                            } catch (Throwable th) {
                                th = th;
                                if (i12 != 1) {
                                }
                                try {
                                    this.f8318b.j();
                                } catch (IOException unused3) {
                                }
                                throw th;
                            }
                        } else {
                            str = null;
                        }
                        list2 = (List) a6.get("icy-name");
                        if (list2 != null) {
                            str2 = (String) list2.get(0);
                            z5 = true;
                        } else {
                            str2 = null;
                        }
                        list3 = (List) a6.get("icy-url");
                        if (list3 != null) {
                            str3 = (String) list3.get(0);
                            z5 = true;
                        } else {
                            str3 = null;
                        }
                        list4 = (List) a6.get("icy-pub");
                        if (list4 != null) {
                            z6 = ((String) list4.get(0)).equals("1");
                            z5 = true;
                        } else {
                            z6 = false;
                        }
                        list5 = (List) a6.get("icy-metaint");
                        if (list5 != null) {
                            String str5 = (String) list5.get(0);
                            try {
                                i10 = Integer.parseInt(str5);
                            } catch (NumberFormatException unused4) {
                                i10 = -1;
                            }
                            if (i10 > 0) {
                                i7 = i10;
                                z5 = true;
                                if (z5) {
                                    g03 = new G0(i6, i7, str, str2, str3, z6);
                                }
                                jf2.f8900y = g03;
                                interfaceC0447at = this.f8318b;
                                g02 = this.f8327m.f8900y;
                                if (g02 == null && (i9 = g02.f8243p) != -1) {
                                    InterfaceC0447at c0950mF = new C0950mF(interfaceC0447at, i9, this);
                                    JF jf3 = this.f8327m;
                                    jf3.getClass();
                                    OF u4 = jf3.u(new IF(0, true));
                                    this.f8325k = u4;
                                    u4.c(JF.f8864W);
                                    interfaceC0447at2 = c0950mF;
                                } else {
                                    interfaceC0447at2 = interfaceC0447at;
                                }
                                this.f8319c.l(interfaceC0447at2, this.f8317a, this.f8318b.f7571k.a(), j7, j8, this.f8320d);
                                if (this.f8327m.f8900y != null && (f6 = (F) this.f8319c.f7415c) != null) {
                                    f7 = f6.f();
                                    if (f7 instanceof C0718h1) {
                                        ((C0718h1) f7).f12328o = true;
                                    }
                                }
                                if (this.f8322h) {
                                    Bt bt2 = this.f8319c;
                                    long j9 = this.f8323i;
                                    F f8 = (F) bt2.f7415c;
                                    f8.getClass();
                                    f8.e(j7, j9);
                                    this.f8322h = false;
                                }
                                i8 = 0;
                                while (true) {
                                    if (i8 != 0) {
                                        break;
                                    }
                                    try {
                                        if (!this.g) {
                                            try {
                                                C0585e0 c0585e0 = this.e;
                                                synchronized (c0585e0) {
                                                    while (!c0585e0.f11932l) {
                                                        c0585e0.wait();
                                                    }
                                                }
                                                Bt bt3 = this.f8319c;
                                                J j10 = this.f8321f;
                                                F f9 = (F) bt3.f7415c;
                                                f9.getClass();
                                                B b6 = (B) bt3.f7416d;
                                                b6.getClass();
                                                i8 = f9.h(b6, j10);
                                                long b7 = this.f8319c.b();
                                                if (b7 > this.f8327m.f8891p + j7) {
                                                    this.e.b();
                                                    JF jf4 = this.f8327m;
                                                    jf4.f8898w.post(jf4.f8897v);
                                                    j7 = b7;
                                                }
                                            } catch (InterruptedException unused5) {
                                                throw new InterruptedIOException();
                                            }
                                        } else {
                                            i8 = 0;
                                            break;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i12 = i8;
                                        if (i12 != 1) {
                                            Bt bt4 = this.f8319c;
                                            if (bt4.b() != j6) {
                                                this.f8321f.f8804k = bt4.b();
                                            }
                                        }
                                        this.f8318b.j();
                                        throw th;
                                    }
                                }
                                if (i8 != 1) {
                                    Bt bt5 = this.f8319c;
                                    if (bt5.b() != j6) {
                                        this.f8321f.f8804k = bt5.b();
                                    }
                                    i12 = i8;
                                }
                                this.f8318b.j();
                                if (i12 != 0) {
                                    return;
                                }
                            } else {
                                try {
                                    AbstractC0821jb.x("Invalid metadata interval: " + str5);
                                } catch (NumberFormatException unused6) {
                                    AbstractC0821jb.x("Invalid metadata interval: ".concat(String.valueOf(str5)));
                                    i7 = i10;
                                    if (z5) {
                                    }
                                    jf2.f8900y = g03;
                                    interfaceC0447at = this.f8318b;
                                    g02 = this.f8327m.f8900y;
                                    if (g02 == null) {
                                    }
                                    interfaceC0447at2 = interfaceC0447at;
                                    this.f8319c.l(interfaceC0447at2, this.f8317a, this.f8318b.f7571k.a(), j7, j8, this.f8320d);
                                    if (this.f8327m.f8900y != null) {
                                    }
                                    if (this.f8322h) {
                                    }
                                    i8 = 0;
                                    while (true) {
                                        if (i8 != 0) {
                                        }
                                    }
                                    if (i8 != 1) {
                                    }
                                    this.f8318b.j();
                                    if (i12 != 0) {
                                    }
                                }
                            }
                        }
                        i7 = -1;
                        if (z5) {
                        }
                        jf2.f8900y = g03;
                        interfaceC0447at = this.f8318b;
                        g02 = this.f8327m.f8900y;
                        if (g02 == null) {
                        }
                        interfaceC0447at2 = interfaceC0447at;
                        this.f8319c.l(interfaceC0447at2, this.f8317a, this.f8318b.f7571k.a(), j7, j8, this.f8320d);
                        if (this.f8327m.f8900y != null) {
                            f7 = f6.f();
                            if (f7 instanceof C0718h1) {
                            }
                        }
                        if (this.f8322h) {
                        }
                        i8 = 0;
                        while (true) {
                            if (i8 != 0) {
                            }
                        }
                        if (i8 != 1) {
                        }
                        this.f8318b.j();
                        if (i12 != 0) {
                        }
                    } else {
                        try {
                            StringBuilder sb = new StringBuilder();
                            j6 = -1;
                            try {
                                sb.append("Invalid bitrate: ");
                                sb.append(str4);
                                AbstractC0821jb.x(sb.toString());
                            } catch (NumberFormatException unused7) {
                                AbstractC0821jb.x("Invalid bitrate header: ".concat(String.valueOf(str4)));
                                i6 = i11;
                                z5 = false;
                                list = (List) a6.get("icy-genre");
                                G0 g032 = null;
                                if (list != null) {
                                }
                                list2 = (List) a6.get("icy-name");
                                if (list2 != null) {
                                }
                                list3 = (List) a6.get("icy-url");
                                if (list3 != null) {
                                }
                                list4 = (List) a6.get("icy-pub");
                                if (list4 != null) {
                                }
                                list5 = (List) a6.get("icy-metaint");
                                if (list5 != null) {
                                }
                                i7 = -1;
                                if (z5) {
                                }
                                jf2.f8900y = g032;
                                interfaceC0447at = this.f8318b;
                                g02 = this.f8327m.f8900y;
                                if (g02 == null) {
                                }
                                interfaceC0447at2 = interfaceC0447at;
                                this.f8319c.l(interfaceC0447at2, this.f8317a, this.f8318b.f7571k.a(), j7, j8, this.f8320d);
                                if (this.f8327m.f8900y != null) {
                                }
                                if (this.f8322h) {
                                }
                                i8 = 0;
                                while (true) {
                                    if (i8 != 0) {
                                    }
                                }
                                if (i8 != 1) {
                                }
                                this.f8318b.j();
                                if (i12 != 0) {
                                }
                            }
                        } catch (NumberFormatException unused8) {
                            j6 = -1;
                        }
                    }
                } else {
                    j6 = -1;
                }
                z5 = false;
                i6 = -1;
                list = (List) a6.get("icy-genre");
                G0 g0322 = null;
                if (list != null) {
                }
                list2 = (List) a6.get("icy-name");
                if (list2 != null) {
                }
                list3 = (List) a6.get("icy-url");
                if (list3 != null) {
                }
                list4 = (List) a6.get("icy-pub");
                if (list4 != null) {
                }
                list5 = (List) a6.get("icy-metaint");
                if (list5 != null) {
                }
                i7 = -1;
                if (z5) {
                }
                jf2.f8900y = g0322;
                interfaceC0447at = this.f8318b;
                g02 = this.f8327m.f8900y;
                if (g02 == null) {
                }
                interfaceC0447at2 = interfaceC0447at;
                this.f8319c.l(interfaceC0447at2, this.f8317a, this.f8318b.f7571k.a(), j7, j8, this.f8320d);
                if (this.f8327m.f8900y != null) {
                }
                if (this.f8322h) {
                }
                i8 = 0;
                while (true) {
                    if (i8 != 0) {
                    }
                }
                if (i8 != 1) {
                }
                this.f8318b.j();
                if (i12 != 0) {
                }
            } catch (Throwable th3) {
                th = th3;
                j6 = -1;
            }
        }
    }

    public final C1455xu b(long j6) {
        Map map = Collections.EMPTY_MAP;
        Map map2 = JF.f8863V;
        Uri uri = this.f8317a;
        if (uri != null) {
            return new C1455xu(uri, map2, j6, -1L, 6);
        }
        throw new IllegalStateException("The uri must be set.");
    }
}
