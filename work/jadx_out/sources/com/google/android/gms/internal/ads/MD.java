package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class MD implements ED {

    /* renamed from: A, reason: collision with root package name */
    public C1064oy f9300A;

    /* renamed from: B, reason: collision with root package name */
    public A0 f9301B;

    /* renamed from: C, reason: collision with root package name */
    public A0 f9302C;

    /* renamed from: D, reason: collision with root package name */
    public A0 f9303D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f9304E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f9305F;

    /* renamed from: G, reason: collision with root package name */
    public int f9306G;

    /* renamed from: H, reason: collision with root package name */
    public int f9307H;

    /* renamed from: I, reason: collision with root package name */
    public int f9308I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9309J;

    /* renamed from: k, reason: collision with root package name */
    public final Context f9310k;

    /* renamed from: l, reason: collision with root package name */
    public final JD f9311l;

    /* renamed from: m, reason: collision with root package name */
    public final PlaybackSession f9312m;

    /* renamed from: s, reason: collision with root package name */
    public String f9318s;

    /* renamed from: t, reason: collision with root package name */
    public PlaybackMetrics.Builder f9319t;

    /* renamed from: u, reason: collision with root package name */
    public int f9320u;

    /* renamed from: x, reason: collision with root package name */
    public AbstractC0320La f9323x;

    /* renamed from: y, reason: collision with root package name */
    public C1064oy f9324y;

    /* renamed from: z, reason: collision with root package name */
    public C1064oy f9325z;

    /* renamed from: o, reason: collision with root package name */
    public final C0353Qd f9314o = new C0353Qd();

    /* renamed from: p, reason: collision with root package name */
    public final C0292Gd f9315p = new C0292Gd();

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f9317r = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f9316q = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final long f9313n = SystemClock.elapsedRealtime();

    /* renamed from: v, reason: collision with root package name */
    public int f9321v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f9322w = 0;

    public MD(Context context, PlaybackSession playbackSession) {
        this.f9310k = context.getApplicationContext();
        this.f9312m = playbackSession;
        JD jd = new JD();
        this.f9311l = jd;
        jd.f8858d = this;
    }

    public final void a(DD dd, String str) {
        C1389wF c1389wF = dd.f7616d;
        if ((c1389wF == null || !c1389wF.b()) && str.equals(this.f9318s)) {
            i();
        }
        this.f9316q.remove(str);
        this.f9317r.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void b(DD dd, int i6, long j6) {
        long longValue;
        C1389wF c1389wF = dd.f7616d;
        if (c1389wF != null) {
            HashMap hashMap = this.f9317r;
            String a6 = this.f9311l.a(dd.f7614b, c1389wF);
            Long l2 = (Long) hashMap.get(a6);
            HashMap hashMap2 = this.f9316q;
            Long l5 = (Long) hashMap2.get(a6);
            long j7 = 0;
            if (l2 == null) {
                longValue = 0;
            } else {
                longValue = l2.longValue();
            }
            hashMap.put(a6, Long.valueOf(longValue + j6));
            if (l5 != null) {
                j7 = l5.longValue();
            }
            hashMap2.put(a6, Long.valueOf(j7 + i6));
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void c(DD dd, C1257tF c1257tF) {
        C1389wF c1389wF = dd.f7616d;
        if (c1389wF != null) {
            A0 a02 = c1257tF.f14260b;
            a02.getClass();
            C1064oy c1064oy = new C1064oy(a02, this.f9311l.a(dd.f7614b, c1389wF), false);
            int i6 = c1257tF.f14259a;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            return;
                        }
                        this.f9300A = c1064oy;
                        return;
                    }
                } else {
                    this.f9325z = c1064oy;
                    return;
                }
            }
            this.f9324y = c1064oy;
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void e(AbstractC0320La abstractC0320La) {
        this.f9323x = abstractC0320La;
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void h(KC kc) {
        this.f9306G += kc.g;
        this.f9307H += kc.e;
    }

    public final void i() {
        long longValue;
        long longValue2;
        int i6;
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f9319t;
        if (builder != null && this.f9309J) {
            builder.setAudioUnderrunCount(this.f9308I);
            this.f9319t.setVideoFramesDropped(this.f9306G);
            this.f9319t.setVideoFramesPlayed(this.f9307H);
            Long l2 = (Long) this.f9316q.get(this.f9318s);
            PlaybackMetrics.Builder builder2 = this.f9319t;
            if (l2 == null) {
                longValue = 0;
            } else {
                longValue = l2.longValue();
            }
            builder2.setNetworkTransferDurationMillis(longValue);
            Long l5 = (Long) this.f9317r.get(this.f9318s);
            PlaybackMetrics.Builder builder3 = this.f9319t;
            if (l5 == null) {
                longValue2 = 0;
            } else {
                longValue2 = l5.longValue();
            }
            builder3.setNetworkBytesRead(longValue2);
            PlaybackMetrics.Builder builder4 = this.f9319t;
            if (l5 != null && l5.longValue() > 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            builder4.setStreamSource(i6);
            PlaybackSession playbackSession = this.f9312m;
            build = this.f9319t.build();
            playbackSession.reportPlaybackMetrics(build);
        }
        this.f9319t = null;
        this.f9318s = null;
        this.f9308I = 0;
        this.f9306G = 0;
        this.f9307H = 0;
        this.f9301B = null;
        this.f9302C = null;
        this.f9303D = null;
        this.f9309J = false;
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void j(C1265tg c1265tg) {
        C1064oy c1064oy = this.f9324y;
        if (c1064oy != null) {
            A0 a02 = (A0) c1064oy.f13483k;
            if (a02.f7136s == -1) {
                S s4 = new S(a02);
                s4.f10057q = c1265tg.f14312a;
                s4.f10058r = c1265tg.f14313b;
                this.f9324y = new C1064oy(new A0(s4), (String) c1064oy.f13484l, false);
            }
        }
    }

    public final void k(AbstractC0519ce abstractC0519ce, C1389wF c1389wF) {
        int i6;
        PlaybackMetrics.Builder builder = this.f9319t;
        if (c1389wF != null) {
            int a6 = abstractC0519ce.a(c1389wF.f15144a);
            char c6 = 65535;
            if (a6 != -1) {
                C0292Gd c0292Gd = this.f9315p;
                int i7 = 0;
                abstractC0519ce.d(a6, c0292Gd, false);
                int i8 = c0292Gd.f8333c;
                C0353Qd c0353Qd = this.f9314o;
                abstractC0519ce.e(i8, c0353Qd, 0L);
                C1072p5 c1072p5 = c0353Qd.f9841b.f14941b;
                int i9 = 2;
                if (c1072p5 != null) {
                    int i10 = AbstractC1230sp.f14158a;
                    Uri uri = c1072p5.f13510a;
                    String scheme = uri.getScheme();
                    if (scheme != null && L.Q("rtsp", scheme)) {
                        i7 = 3;
                    } else {
                        String lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment != null) {
                            int lastIndexOf = lastPathSegment.lastIndexOf(46);
                            if (lastIndexOf >= 0) {
                                String j6 = L.j(lastPathSegment.substring(lastIndexOf + 1));
                                switch (j6.hashCode()) {
                                    case 104579:
                                        if (j6.equals("ism")) {
                                            c6 = 2;
                                            break;
                                        }
                                        break;
                                    case 108321:
                                        if (j6.equals("mpd")) {
                                            c6 = 0;
                                            break;
                                        }
                                        break;
                                    case 3242057:
                                        if (j6.equals("isml")) {
                                            c6 = 3;
                                            break;
                                        }
                                        break;
                                    case 3299913:
                                        if (j6.equals("m3u8")) {
                                            c6 = 1;
                                            break;
                                        }
                                        break;
                                }
                                if (c6 != 0) {
                                    if (c6 != 1) {
                                        if (c6 != 2 && c6 != 3) {
                                            i6 = 4;
                                        } else {
                                            i6 = 1;
                                        }
                                    } else {
                                        i6 = 2;
                                    }
                                } else {
                                    i6 = 0;
                                }
                                if (i6 != 4) {
                                    i7 = i6;
                                }
                            }
                            String path = uri.getPath();
                            path.getClass();
                            Matcher matcher = AbstractC1230sp.g.matcher(path);
                            if (matcher.matches()) {
                                String group = matcher.group(2);
                                if (group != null) {
                                    if (!group.contains("format=mpd-time-csf")) {
                                        if (group.contains("format=m3u8-aapl")) {
                                            i7 = 2;
                                        }
                                    }
                                }
                                i7 = 1;
                            }
                        }
                        i7 = 4;
                    }
                    if (i7 != 0) {
                        if (i7 != 1) {
                            if (i7 != 2) {
                                i7 = 1;
                            } else {
                                i7 = 4;
                            }
                        } else {
                            i7 = 5;
                        }
                    } else {
                        i7 = 3;
                    }
                }
                builder.setStreamType(i7);
                long j7 = c0353Qd.f9847j;
                if (j7 != -9223372036854775807L && !c0353Qd.f9846i && !c0353Qd.g && !c0353Qd.b()) {
                    builder.setMediaDurationMillis(AbstractC1230sp.x(j7));
                }
                if (true != c0353Qd.b()) {
                    i9 = 1;
                }
                builder.setPlaybackType(i9);
                this.f9309J = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void l(int i6) {
        if (i6 == 1) {
            this.f9304E = true;
            i6 = 1;
        }
        this.f9320u = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x0267, code lost:
    
        if (r10 != 1) goto L164;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cb A[PHI: r6
      0x01cb: PHI (r6v50 int) = (r6v31 int), (r6v82 int) binds: [B:205:0x02c8, B:132:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ce A[PHI: r6
      0x01ce: PHI (r6v49 int) = (r6v31 int), (r6v82 int) binds: [B:205:0x02c8, B:132:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d1 A[PHI: r6
      0x01d1: PHI (r6v48 int) = (r6v31 int), (r6v82 int) binds: [B:205:0x02c8, B:132:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d4 A[PHI: r6
      0x01d4: PHI (r6v47 int) = (r6v31 int), (r6v82 int) binds: [B:205:0x02c8, B:132:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03ff  */
    @Override // com.google.android.gms.internal.ads.ED
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(BD bd, C0620es c0620es) {
        C1064oy c1064oy;
        int i6;
        int i7;
        ZC zc;
        int i8;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis;
        PlaybackStateEvent build;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis2;
        NetworkEvent build2;
        int i9;
        int i10;
        int i11;
        boolean z5;
        int i12;
        int i13;
        int i14;
        boolean z6;
        int i15;
        int errorCode;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis3;
        PlaybackErrorEvent.Builder errorCode2;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build3;
        C0995nG c0995nG;
        int i16;
        int i17;
        if (((r) c0620es.f12061k).f13914a.size() != 0) {
            int i18 = 0;
            for (int i19 = 0; i19 < ((r) c0620es.f12061k).f13914a.size(); i19++) {
                int a6 = ((r) c0620es.f12061k).a(i19);
                DD dd = (DD) ((SparseArray) c0620es.f12062l).get(a6);
                dd.getClass();
                if (a6 == 0) {
                    JD jd = this.f9311l;
                    synchronized (jd) {
                        try {
                            if (jd.f8858d != null) {
                                AbstractC0519ce abstractC0519ce = jd.e;
                                jd.e = dd.f7614b;
                                Iterator it = jd.f8857c.values().iterator();
                                while (it.hasNext()) {
                                    ID id = (ID) it.next();
                                    if (id.b(abstractC0519ce, jd.e) && !id.a(dd)) {
                                    }
                                    it.remove();
                                    if (id.e) {
                                        if (id.f8715a.equals(jd.f8859f)) {
                                            jd.f(id);
                                        }
                                        jd.f8858d.a(dd, id.f8715a);
                                    }
                                }
                                jd.g(dd);
                            } else {
                                throw null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (a6 == 11) {
                    this.f9311l.d(dd, this.f9320u);
                } else {
                    this.f9311l.c(dd);
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (c0620es.d(0)) {
                DD dd2 = (DD) ((SparseArray) c0620es.f12062l).get(0);
                dd2.getClass();
                if (this.f9319t != null) {
                    k(dd2.f7614b, dd2.f7616d);
                }
            }
            if (c0620es.d(2) && this.f9319t != null) {
                AbstractC1191ru abstractC1191ru = bd.n1().f7900a;
                int size = abstractC1191ru.size();
                int i20 = 0;
                loop2: while (true) {
                    if (i20 < size) {
                        C0252Af c0252Af = (C0252Af) abstractC1191ru.get(i20);
                        int i21 = 0;
                        while (true) {
                            i17 = i20 + 1;
                            if (i21 < c0252Af.f7181a) {
                                if (c0252Af.e[i21] && (c0995nG = c0252Af.f7182b.f14107d[i21].f7133p) != null) {
                                    break loop2;
                                } else {
                                    i21++;
                                }
                            }
                        }
                    } else {
                        c0995nG = null;
                        break;
                    }
                    i20 = i17;
                }
                if (c0995nG != null) {
                    PlaybackMetrics.Builder builder = this.f9319t;
                    int i22 = AbstractC1230sp.f14158a;
                    int i23 = 0;
                    while (true) {
                        if (i23 < c0995nG.f13246n) {
                            UUID uuid = c0995nG.f13243k[i23].f11191l;
                            if (uuid.equals(AbstractC0598eD.f11999d)) {
                                i16 = 3;
                                break;
                            } else if (uuid.equals(AbstractC0598eD.e)) {
                                i16 = 2;
                                break;
                            } else {
                                if (uuid.equals(AbstractC0598eD.f11998c)) {
                                    i16 = 6;
                                    break;
                                }
                                i23++;
                            }
                        } else {
                            i16 = 1;
                            break;
                        }
                    }
                    builder.setDrmType(i16);
                }
            }
            if (c0620es.d(1011)) {
                this.f9308I++;
            }
            AbstractC0320La abstractC0320La = this.f9323x;
            if (abstractC0320La != null) {
                Context context = this.f9310k;
                if (abstractC0320La.f9166k == 1001) {
                    i15 = 20;
                } else {
                    PC pc = (PC) abstractC0320La;
                    if (pc.f9696m == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i24 = pc.f9700q;
                    Throwable cause = abstractC0320La.getCause();
                    cause.getClass();
                    int i25 = 28;
                    if (cause instanceof IOException) {
                        if (cause instanceof C0539cy) {
                            i18 = ((C0539cy) cause).f11673m;
                            i15 = 5;
                        } else {
                            if (cause instanceof C1303ua) {
                                i15 = 11;
                            } else {
                                boolean z7 = cause instanceof Dx;
                                if (!z7 && !(cause instanceof C0683gA)) {
                                    if (abstractC0320La.f9166k == 1002) {
                                        i15 = 21;
                                    } else if (cause instanceof AE) {
                                        Throwable cause2 = cause.getCause();
                                        cause2.getClass();
                                        int i26 = AbstractC1230sp.f14158a;
                                        if (cause2 instanceof MediaDrm.MediaDrmStateException) {
                                            errorCode = AbstractC1230sp.q(((MediaDrm.MediaDrmStateException) cause2).getDiagnosticInfo());
                                            switch (AbstractC1230sp.p(errorCode)) {
                                                case 6002:
                                                    i25 = 24;
                                                    break;
                                                case 6003:
                                                    break;
                                                case 6004:
                                                    i25 = 25;
                                                    break;
                                                case 6005:
                                                    i25 = 26;
                                                    break;
                                                default:
                                                    i25 = 27;
                                                    break;
                                            }
                                            i18 = errorCode;
                                            i15 = i25;
                                        } else if (AbstractC1230sp.f14158a >= 23 && AbstractC1186rp.A(cause2)) {
                                            i15 = 27;
                                        } else if (cause2 instanceof NotProvisionedException) {
                                            i15 = 24;
                                        } else if (cause2 instanceof DeniedByServerException) {
                                            i15 = 29;
                                        } else {
                                            if (!(cause2 instanceof EE)) {
                                                i15 = 30;
                                            }
                                            i15 = 23;
                                        }
                                    } else if ((cause instanceof C0538cx) && (cause.getCause() instanceof FileNotFoundException)) {
                                        Throwable cause3 = cause.getCause();
                                        cause3.getClass();
                                        Throwable cause4 = cause3.getCause();
                                        int i27 = AbstractC1230sp.f14158a;
                                        i15 = ((cause4 instanceof ErrnoException) && ((ErrnoException) cause4).errno == OsConstants.EACCES) ? 32 : 31;
                                    } else {
                                        i15 = 9;
                                    }
                                } else if (Mn.f(context).c() == 1) {
                                    i15 = 3;
                                } else {
                                    Throwable cause5 = cause.getCause();
                                    i15 = cause5 instanceof UnknownHostException ? 6 : cause5 instanceof SocketTimeoutException ? 7 : (z7 && ((Dx) cause).f7846l == 1) ? 4 : 8;
                                }
                            }
                            i18 = 0;
                        }
                    } else {
                        if (z6) {
                            i15 = 35;
                            if (i24 != 0) {
                            }
                            i18 = 0;
                        }
                        if (z6 && i24 == 3) {
                            i15 = 15;
                        } else {
                            if (!z6 || i24 != 2) {
                                if (cause instanceof SE) {
                                    i18 = AbstractC1230sp.q(((SE) cause).f10113m);
                                    i15 = 13;
                                } else if (cause instanceof NE) {
                                    i18 = ((NE) cause).f9451k;
                                    i15 = 14;
                                } else if (cause instanceof OutOfMemoryError) {
                                    i15 = 14;
                                } else if (cause instanceof C0599eE) {
                                    i18 = ((C0599eE) cause).f12000k;
                                    i15 = 17;
                                } else if (cause instanceof C0643fE) {
                                    i18 = ((C0643fE) cause).f12109k;
                                    i15 = 18;
                                } else if (cause instanceof MediaCodec.CryptoException) {
                                    errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                    switch (AbstractC1230sp.p(errorCode)) {
                                    }
                                    i18 = errorCode;
                                    i15 = i25;
                                } else {
                                    i15 = 22;
                                }
                            }
                            i15 = 23;
                        }
                        i18 = 0;
                    }
                }
                PlaybackSession playbackSession = this.f9312m;
                timeSinceCreatedMillis3 = LD.i().setTimeSinceCreatedMillis(elapsedRealtime - this.f9313n);
                errorCode2 = timeSinceCreatedMillis3.setErrorCode(i15);
                subErrorCode = errorCode2.setSubErrorCode(i18);
                exception = subErrorCode.setException(abstractC0320La);
                build3 = exception.build();
                playbackSession.reportPlaybackErrorEvent(build3);
                this.f9309J = true;
                this.f9323x = null;
            }
            if (c0620es.d(2)) {
                C0280Ef n12 = bd.n1();
                boolean a7 = n12.a(2);
                boolean a8 = n12.a(1);
                boolean a9 = n12.a(3);
                if (!a7 && !a8) {
                    if (a9) {
                        z5 = true;
                    }
                } else {
                    z5 = a9;
                }
                if (!a7 && !AbstractC1230sp.c(this.f9301B, null)) {
                    if (this.f9301B == null) {
                        i14 = 1;
                    } else {
                        i14 = 0;
                    }
                    this.f9301B = null;
                    i6 = 4;
                    o(1, elapsedRealtime, null, i14);
                } else {
                    i6 = 4;
                }
                if (!a8 && !AbstractC1230sp.c(this.f9302C, null)) {
                    if (this.f9302C == null) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    this.f9302C = null;
                    o(0, elapsedRealtime, null, i13);
                }
                if (!z5 && !AbstractC1230sp.c(this.f9303D, null)) {
                    if (this.f9303D == null) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                    this.f9303D = null;
                    o(2, elapsedRealtime, null, i12);
                }
                c1064oy = null;
                if (p(this.f9324y)) {
                    A0 a02 = (A0) this.f9324y.f13483k;
                    if (a02.f7136s != -1) {
                        if (!AbstractC1230sp.c(this.f9301B, a02)) {
                            if (this.f9301B == null) {
                                i11 = 1;
                            } else {
                                i11 = 0;
                            }
                            this.f9301B = a02;
                            o(1, elapsedRealtime, a02, i11);
                        }
                        this.f9324y = c1064oy;
                    }
                }
                if (p(this.f9325z)) {
                    A0 a03 = (A0) this.f9325z.f13483k;
                    if (!AbstractC1230sp.c(this.f9302C, a03)) {
                        if (this.f9302C == null) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        this.f9302C = a03;
                        o(0, elapsedRealtime, a03, i10);
                    }
                    this.f9325z = c1064oy;
                }
                if (p(this.f9300A)) {
                    A0 a04 = (A0) this.f9300A.f13483k;
                    if (!AbstractC1230sp.c(this.f9303D, a04)) {
                        if (this.f9303D == null) {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        this.f9303D = a04;
                        o(2, elapsedRealtime, a04, i9);
                    }
                    this.f9300A = c1064oy;
                }
                switch (Mn.f(this.f9310k).c()) {
                    case 0:
                        i7 = 0;
                        break;
                    case 1:
                        i7 = 9;
                        break;
                    case 2:
                        i7 = 2;
                        break;
                    case 3:
                        i7 = 4;
                        break;
                    case 4:
                        i7 = 5;
                        break;
                    case 5:
                        i7 = 6;
                        break;
                    case 6:
                    case 8:
                    default:
                        i7 = 1;
                        break;
                    case 7:
                        i7 = 3;
                        break;
                    case 9:
                        i7 = 8;
                        break;
                    case 10:
                        i7 = 7;
                        break;
                }
                if (i7 != this.f9322w) {
                    this.f9322w = i7;
                    PlaybackSession playbackSession2 = this.f9312m;
                    networkType = LD.g().setNetworkType(i7);
                    timeSinceCreatedMillis2 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - this.f9313n);
                    build2 = timeSinceCreatedMillis2.build();
                    playbackSession2.reportNetworkEvent(build2);
                }
                if (bd.c() != 2) {
                    this.f9304E = false;
                }
                bd.f7297n.a();
                zc = bd.f7296m;
                zc.v1();
                if (zc.f11168b0.f14244f != null) {
                    this.f9305F = false;
                } else if (c0620es.d(10)) {
                    this.f9305F = true;
                }
                int c6 = bd.c();
                if (!this.f9304E) {
                    i8 = 5;
                } else if (this.f9305F) {
                    i8 = 13;
                } else if (c6 == i6) {
                    i8 = 11;
                } else {
                    i8 = 12;
                    if (c6 == 2) {
                        int i28 = this.f9321v;
                        if (i28 == 0 || i28 == 2 || i28 == 12) {
                            i8 = 2;
                        } else if (!bd.o1()) {
                            i8 = 7;
                        } else if (bd.h() != 0) {
                            i8 = 10;
                        } else {
                            i8 = 6;
                        }
                    } else if (c6 == 3) {
                        if (!bd.o1()) {
                            i8 = 4;
                        } else if (bd.h() != 0) {
                            i8 = 9;
                        } else {
                            i8 = 3;
                        }
                    } else if (c6 != 1 || this.f9321v == 0) {
                        i8 = this.f9321v;
                    }
                }
                if (this.f9321v != i8) {
                    this.f9321v = i8;
                    this.f9309J = true;
                    PlaybackSession playbackSession3 = this.f9312m;
                    state = LD.n().setState(this.f9321v);
                    timeSinceCreatedMillis = state.setTimeSinceCreatedMillis(elapsedRealtime - this.f9313n);
                    build = timeSinceCreatedMillis.build();
                    playbackSession3.reportPlaybackStateEvent(build);
                }
                if (!c0620es.d(1028)) {
                    JD jd2 = this.f9311l;
                    DD dd3 = (DD) ((SparseArray) c0620es.f12062l).get(1028);
                    dd3.getClass();
                    jd2.b(dd3);
                    return;
                }
                return;
            }
            c1064oy = null;
            i6 = 4;
            if (p(this.f9324y)) {
            }
            if (p(this.f9325z)) {
            }
            if (p(this.f9300A)) {
            }
            switch (Mn.f(this.f9310k).c()) {
            }
            if (i7 != this.f9322w) {
            }
            if (bd.c() != 2) {
            }
            bd.f7297n.a();
            zc = bd.f7296m;
            zc.v1();
            if (zc.f11168b0.f14244f != null) {
            }
            int c62 = bd.c();
            if (!this.f9304E) {
            }
            if (this.f9321v != i8) {
            }
            if (!c0620es.d(1028)) {
            }
        }
    }

    public final void o(int i6, long j6, A0 a02, int i7) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        int i8;
        String str;
        timeSinceCreatedMillis = LD.o(i6).setTimeSinceCreatedMillis(j6 - this.f9313n);
        if (a02 != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i7 != 1) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i8);
            String str2 = a02.f7129l;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = a02.f7130m;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = a02.f7127j;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i9 = a02.f7126i;
            if (i9 != -1) {
                timeSinceCreatedMillis.setBitrate(i9);
            }
            int i10 = a02.f7135r;
            if (i10 != -1) {
                timeSinceCreatedMillis.setWidth(i10);
            }
            int i11 = a02.f7136s;
            if (i11 != -1) {
                timeSinceCreatedMillis.setHeight(i11);
            }
            int i12 = a02.f7143z;
            if (i12 != -1) {
                timeSinceCreatedMillis.setChannelCount(i12);
            }
            int i13 = a02.f7112A;
            if (i13 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i13);
            }
            String str5 = a02.f7123d;
            if (str5 != null) {
                int i14 = AbstractC1230sp.f14158a;
                String[] split = str5.split("-", -1);
                String str6 = split[0];
                if (split.length >= 2) {
                    str = split[1];
                } else {
                    str = null;
                }
                Pair create = Pair.create(str6, str);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f6 = a02.f7137t;
            if (f6 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f6);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f9309J = true;
        PlaybackSession playbackSession = this.f9312m;
        build = timeSinceCreatedMillis.build();
        playbackSession.reportTrackChangeEvent(build);
    }

    public final boolean p(C1064oy c1064oy) {
        String str;
        if (c1064oy != null) {
            JD jd = this.f9311l;
            String str2 = (String) c1064oy.f13484l;
            synchronized (jd) {
                str = jd.f8859f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void n() {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void d(A0 a02) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void f(IOException iOException) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void g(A0 a02) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void j0(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void z(int i6) {
    }
}
