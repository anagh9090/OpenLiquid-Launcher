package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.iE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775iE {

    /* renamed from: A, reason: collision with root package name */
    public long f12469A;

    /* renamed from: B, reason: collision with root package name */
    public long f12470B;

    /* renamed from: C, reason: collision with root package name */
    public long f12471C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f12472D;

    /* renamed from: E, reason: collision with root package name */
    public long f12473E;

    /* renamed from: F, reason: collision with root package name */
    public long f12474F;

    /* renamed from: a, reason: collision with root package name */
    public final Cl f12475a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f12476b;

    /* renamed from: c, reason: collision with root package name */
    public AudioTrack f12477c;

    /* renamed from: d, reason: collision with root package name */
    public int f12478d;
    public C0731hE e;

    /* renamed from: f, reason: collision with root package name */
    public int f12479f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public long f12480h;

    /* renamed from: i, reason: collision with root package name */
    public float f12481i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f12482j;

    /* renamed from: k, reason: collision with root package name */
    public long f12483k;

    /* renamed from: l, reason: collision with root package name */
    public long f12484l;

    /* renamed from: m, reason: collision with root package name */
    public Method f12485m;

    /* renamed from: n, reason: collision with root package name */
    public long f12486n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12487o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f12488p;

    /* renamed from: q, reason: collision with root package name */
    public long f12489q;

    /* renamed from: r, reason: collision with root package name */
    public long f12490r;

    /* renamed from: s, reason: collision with root package name */
    public long f12491s;

    /* renamed from: t, reason: collision with root package name */
    public long f12492t;

    /* renamed from: u, reason: collision with root package name */
    public long f12493u;

    /* renamed from: v, reason: collision with root package name */
    public int f12494v;

    /* renamed from: w, reason: collision with root package name */
    public int f12495w;

    /* renamed from: x, reason: collision with root package name */
    public long f12496x;

    /* renamed from: y, reason: collision with root package name */
    public long f12497y;

    /* renamed from: z, reason: collision with root package name */
    public long f12498z;

    public C0775iE(Cl cl) {
        this.f12475a = cl;
        try {
            this.f12485m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f12476b = new long[10];
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01fd A[Catch: Exception -> 0x0237, TryCatch #0 {Exception -> 0x0237, blocks: (B:33:0x01f9, B:35:0x01fd, B:37:0x021d, B:39:0x0236), top: B:32:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0236 A[Catch: Exception -> 0x0237, TRY_LEAVE, TryCatch #0 {Exception -> 0x0237, blocks: (B:33:0x01f9, B:35:0x01fd, B:37:0x021d, B:39:0x0236), top: B:32:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(boolean z5) {
        C0775iE c0775iE;
        C1300uE c1300uE;
        long j6;
        float f6;
        C0731hE c0731hE;
        boolean z6;
        long t5;
        long j7;
        long j8;
        C1066p c1066p;
        Handler handler;
        boolean timestamp;
        long j9;
        Method method;
        AudioTrack audioTrack;
        AudioTrack audioTrack2 = this.f12477c;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        C1300uE c1300uE2 = (C1300uE) this.f12475a.f7545l;
        if (playState == 3) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f12484l >= 30000) {
                long v5 = AbstractC1230sp.v(this.f12479f, d());
                if (v5 != 0) {
                    int i6 = this.f12494v;
                    f6 = 1.0f;
                    float f7 = this.f12481i;
                    if (f7 == 1.0f) {
                        j6 = 1000;
                    } else {
                        j6 = 1000;
                        v5 = Math.round(v5 / f7);
                    }
                    long[] jArr = this.f12476b;
                    jArr[i6] = v5 - nanoTime;
                    this.f12494v = (this.f12494v + 1) % 10;
                    int i7 = this.f12495w;
                    if (i7 < 10) {
                        this.f12495w = i7 + 1;
                    }
                    this.f12484l = nanoTime;
                    this.f12483k = 0L;
                    int i8 = 0;
                    while (true) {
                        int i9 = this.f12495w;
                        if (i8 >= i9) {
                            break;
                        }
                        this.f12483k = (jArr[i8] / i9) + this.f12483k;
                        i8++;
                    }
                }
            } else {
                j6 = 1000;
                f6 = 1.0f;
            }
            if (!this.g) {
                C0731hE c0731hE2 = this.e;
                c0731hE2.getClass();
                long j10 = nanoTime - c0731hE2.e;
                long j11 = c0731hE2.f12360d;
                C1245t3 c1245t3 = c0731hE2.f12357a;
                if (j10 >= j11) {
                    c0731hE2.e = nanoTime;
                    AudioTrack audioTrack3 = (AudioTrack) c1245t3.f14206d;
                    AudioTimestamp audioTimestamp = (AudioTimestamp) c1245t3.e;
                    timestamp = audioTrack3.getTimestamp(audioTimestamp);
                    if (timestamp) {
                        long j12 = audioTimestamp.framePosition;
                        if (c1245t3.f14204b > j12) {
                            c1245t3.f14203a++;
                        }
                        c1245t3.f14204b = j12;
                        c1245t3.f14205c = j12 + (c1245t3.f14203a << 32);
                    }
                    int i10 = c0731hE2.f12358b;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    if (timestamp) {
                                        c0731hE2.a(0);
                                        timestamp = true;
                                    }
                                }
                            } else {
                                if (!timestamp) {
                                    c0731hE2.a(0);
                                }
                                timestamp = true;
                            }
                        } else if (timestamp) {
                            if (c1245t3.f14205c > c0731hE2.f12361f) {
                                c0731hE2.a(2);
                            }
                            timestamp = true;
                        } else {
                            c0731hE2.a(0);
                        }
                    } else if (timestamp) {
                        if (audioTimestamp.nanoTime / j6 >= c0731hE2.f12359c) {
                            c0731hE2.f12361f = c1245t3.f14205c;
                            c0731hE2.a(1);
                            timestamp = true;
                        }
                    } else if (nanoTime - c0731hE2.f12359c > 500000) {
                        c0731hE2.a(3);
                    }
                    if (timestamp) {
                        c0775iE = this;
                        c1300uE = c1300uE2;
                        j9 = 5000000;
                    } else {
                        long j13 = ((AudioTimestamp) c1245t3.e).nanoTime / j6;
                        long j14 = c1245t3.f14205c;
                        j9 = 5000000;
                        long v6 = AbstractC1230sp.v(this.f12479f, d());
                        if (Math.abs(j13 - nanoTime) > 5000000) {
                            c1300uE = c1300uE2;
                            AbstractC0821jb.x("Spurious audio timestamp (system clock mismatch): " + j14 + ", " + j13 + ", " + nanoTime + ", " + v6 + ", " + c1300uE2.a() + ", " + c1300uE2.b());
                            c0731hE2.a(4);
                            c0775iE = this;
                        } else {
                            c1300uE = c1300uE2;
                            if (Math.abs(AbstractC1230sp.v(this.f12479f, j14) - v6) > 5000000) {
                                AbstractC0821jb.x("Spurious audio timestamp (frame position mismatch): " + j14 + ", " + j13 + ", " + nanoTime + ", " + v6 + ", " + c1300uE.a() + ", " + c1300uE.b());
                                c0731hE2.a(4);
                            } else if (c0731hE2.f12358b == 4) {
                                c0731hE2.a(0);
                                c0775iE = this;
                            }
                            c0775iE = this;
                        }
                    }
                    if (c0775iE.f12488p && (method = c0775iE.f12485m) != null && nanoTime - c0775iE.f12489q >= 500000) {
                        try {
                            audioTrack = c0775iE.f12477c;
                        } catch (Exception unused) {
                            c0775iE.f12485m = null;
                        }
                        if (audioTrack == null) {
                            Integer num = (Integer) method.invoke(audioTrack, null);
                            int i11 = AbstractC1230sp.f14158a;
                            long intValue = (num.intValue() * j6) - c0775iE.f12480h;
                            c0775iE.f12486n = intValue;
                            long max = Math.max(intValue, 0L);
                            c0775iE.f12486n = max;
                            if (max > j9) {
                                AbstractC0821jb.x("Ignoring impossibly large audio latency: " + max);
                                c0775iE.f12486n = 0L;
                            }
                            c0775iE.f12489q = nanoTime;
                        } else {
                            throw null;
                        }
                    }
                }
                timestamp = false;
                if (timestamp) {
                }
                if (c0775iE.f12488p) {
                    audioTrack = c0775iE.f12477c;
                    if (audioTrack == null) {
                    }
                }
            } else {
                c0775iE = this;
                c1300uE = c1300uE2;
            }
            long nanoTime2 = System.nanoTime() / j6;
            c0731hE = c0775iE.e;
            c0731hE.getClass();
            if (c0731hE.f12358b != 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                C1245t3 c1245t32 = c0731hE.f12357a;
                j7 = AbstractC1230sp.t(nanoTime2 - (((AudioTimestamp) c1245t32.e).nanoTime / j6), c0775iE.f12481i) + AbstractC1230sp.v(c0775iE.f12479f, c1245t32.f14205c);
            } else {
                if (c0775iE.f12495w == 0) {
                    t5 = AbstractC1230sp.v(c0775iE.f12479f, c0775iE.d());
                } else {
                    t5 = AbstractC1230sp.t(c0775iE.f12483k + nanoTime2, c0775iE.f12481i);
                }
                j7 = t5;
                if (!z5) {
                    j7 = Math.max(0L, j7 - c0775iE.f12486n);
                }
            }
            if (c0775iE.f12472D != z6) {
                c0775iE.f12474F = c0775iE.f12471C;
                c0775iE.f12473E = c0775iE.f12470B;
            }
            j8 = nanoTime2 - c0775iE.f12474F;
            if (j8 < 1000000) {
                long t6 = AbstractC1230sp.t(j8, c0775iE.f12481i) + c0775iE.f12473E;
                long j15 = (j8 * j6) / 1000000;
                j7 = (((j6 - j15) * t6) + (j7 * j15)) / j6;
            }
            if (!c0775iE.f12482j) {
                long j16 = c0775iE.f12470B;
                if (j7 > j16) {
                    c0775iE.f12482j = true;
                    float f8 = c0775iE.f12481i;
                    long x2 = AbstractC1230sp.x(j7 - j16);
                    if (f8 != f6) {
                        x2 = Math.round(x2 / f8);
                    }
                    long currentTimeMillis = System.currentTimeMillis() - AbstractC1230sp.x(x2);
                    C1103pt c1103pt = c1300uE.f14762m;
                    if (c1103pt != null && (handler = (c1066p = ((C1388wE) c1103pt.f13715l).f15132H0).f13485a) != null) {
                        handler.post(new RunnableC0425aE(c1066p, currentTimeMillis));
                    }
                }
            }
            c0775iE.f12471C = nanoTime2;
            c0775iE.f12470B = j7;
            c0775iE.f12472D = z6;
            return j7;
        }
        c0775iE = this;
        c1300uE = c1300uE2;
        j6 = 1000;
        f6 = 1.0f;
        long nanoTime22 = System.nanoTime() / j6;
        c0731hE = c0775iE.e;
        c0731hE.getClass();
        if (c0731hE.f12358b != 2) {
        }
        if (!z6) {
        }
        if (c0775iE.f12472D != z6) {
        }
        j8 = nanoTime22 - c0775iE.f12474F;
        if (j8 < 1000000) {
        }
        if (!c0775iE.f12482j) {
        }
        c0775iE.f12471C = nanoTime22;
        c0775iE.f12470B = j7;
        c0775iE.f12472D = z6;
        return j7;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(AudioTrack audioTrack, boolean z5, int i6, int i7, int i8) {
        boolean z6;
        boolean d6;
        long j6;
        this.f12477c = audioTrack;
        this.f12478d = i8;
        this.e = new C0731hE(audioTrack);
        this.f12479f = audioTrack.getSampleRate();
        if (z5 && AbstractC1230sp.f14158a < 23) {
            z6 = true;
            if (i6 != 5) {
                if (i6 == 6) {
                    i6 = 6;
                }
            }
            this.g = z6;
            d6 = AbstractC1230sp.d(i6);
            this.f12488p = d6;
            if (!d6) {
                j6 = AbstractC1230sp.v(this.f12479f, i8 / i7);
            } else {
                j6 = -9223372036854775807L;
            }
            this.f12480h = j6;
            this.f12491s = 0L;
            this.f12492t = 0L;
            this.f12493u = 0L;
            this.f12487o = false;
            this.f12496x = -9223372036854775807L;
            this.f12497y = -9223372036854775807L;
            this.f12489q = 0L;
            this.f12486n = 0L;
            this.f12481i = 1.0f;
        }
        z6 = false;
        this.g = z6;
        d6 = AbstractC1230sp.d(i6);
        this.f12488p = d6;
        if (!d6) {
        }
        this.f12480h = j6;
        this.f12491s = 0L;
        this.f12492t = 0L;
        this.f12493u = 0L;
        this.f12487o = false;
        this.f12496x = -9223372036854775807L;
        this.f12497y = -9223372036854775807L;
        this.f12489q = 0L;
        this.f12486n = 0L;
        this.f12481i = 1.0f;
    }

    public final boolean c(long j6) {
        long a6 = a(false);
        int i6 = this.f12479f;
        int i7 = AbstractC1230sp.f14158a;
        if (j6 <= AbstractC1230sp.w(a6, i6, 1000000L, RoundingMode.CEILING)) {
            if (this.g) {
                AudioTrack audioTrack = this.f12477c;
                audioTrack.getClass();
                if (audioTrack.getPlayState() == 2 && d() == 0) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final long d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i6 = 2;
        if (this.f12496x != -9223372036854775807L) {
            AudioTrack audioTrack = this.f12477c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.f12498z;
            }
            return Math.min(this.f12469A, this.f12498z + AbstractC1230sp.w(AbstractC1230sp.t(AbstractC1230sp.u(elapsedRealtime) - this.f12496x, this.f12481i), this.f12479f, 1000000L, RoundingMode.CEILING));
        }
        if (elapsedRealtime - this.f12490r >= 5) {
            AudioTrack audioTrack2 = this.f12477c;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack2.getPlaybackHeadPosition() & 4294967295L;
                long j6 = 0;
                if (this.g) {
                    if (playState == 2) {
                        if (playbackHeadPosition == 0) {
                            this.f12493u = this.f12491s;
                        }
                    } else {
                        i6 = playState;
                    }
                    playbackHeadPosition += this.f12493u;
                    playState = i6;
                }
                if (AbstractC1230sp.f14158a <= 29) {
                    if (playbackHeadPosition == 0) {
                        if (this.f12491s > 0 && playState == 3) {
                            if (this.f12497y == -9223372036854775807L) {
                                this.f12497y = elapsedRealtime;
                            }
                        }
                    } else {
                        j6 = playbackHeadPosition;
                    }
                    this.f12497y = -9223372036854775807L;
                    playbackHeadPosition = j6;
                }
                if (this.f12491s > playbackHeadPosition) {
                    this.f12492t++;
                }
                this.f12491s = playbackHeadPosition;
            }
            this.f12490r = elapsedRealtime;
        }
        return this.f12491s + (this.f12492t << 32);
    }
}
