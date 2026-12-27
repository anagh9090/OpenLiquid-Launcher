package V0;

import E1.h;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Trace;
import android.support.v4.media.session.i;
import android.util.Log;
import com.bumptech.glide.manager.s;
import com.bumptech.glide.manager.t;
import com.bumptech.glide.module.AppGlideModule;
import com.google.android.gms.ads.internal.util.p;
import com.google.android.gms.internal.ads.A0;
import com.google.android.gms.internal.ads.AbstractC0928lu;
import com.google.android.gms.internal.ads.AbstractC1191ru;
import com.google.android.gms.internal.ads.AbstractC1230sp;
import com.google.android.gms.internal.ads.C0427aG;
import com.google.android.gms.internal.ads.C0459b4;
import com.google.android.gms.internal.ads.C0601eG;
import com.google.android.gms.internal.ads.C0633f4;
import com.google.android.gms.internal.ads.C0863kG;
import com.google.android.gms.internal.ads.C0946mB;
import com.google.android.gms.internal.ads.C1189rs;
import com.google.android.gms.internal.ads.C1219se;
import com.google.android.gms.internal.ads.C1421x3;
import com.google.android.gms.internal.ads.InterfaceC0733hG;
import com.google.android.gms.internal.ads.Iu;
import com.google.android.gms.internal.ads.K3;
import com.google.android.gms.internal.ads.RunnableC0746hm;
import com.google.android.gms.internal.ads.YF;
import com.google.android.gms.internal.ads.Ym;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import r2.l;

/* loaded from: classes.dex */
public final class b implements s1.g, t, InterfaceC0733hG {

    /* renamed from: o, reason: collision with root package name */
    public static volatile int f3635o = 1;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3636k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f3637l;

    /* renamed from: m, reason: collision with root package name */
    public Object f3638m;

    /* renamed from: n, reason: collision with root package name */
    public Object f3639n;

    public b(Context context, ExecutorService executorService, l lVar, boolean z5) {
        this.f3637l = context;
        this.f3638m = executorService;
        this.f3639n = lVar;
        this.f3636k = z5;
    }

    public static b f(Context context, ExecutorService executorService, boolean z5) {
        r2.g gVar = new r2.g();
        if (z5) {
            executorService.execute(new Ym(11, context, gVar));
        } else {
            executorService.execute(new RunnableC0746hm(13, gVar));
        }
        return new b(context, executorService, gVar.f23886a, z5);
    }

    @Override // com.bumptech.glide.manager.t
    public void a() {
        ((ConnectivityManager) ((Z0.l) this.f3638m).get()).unregisterNetworkCallback((androidx.work.impl.constraints.trackers.e) this.f3639n);
    }

    @Override // com.bumptech.glide.manager.t
    public boolean b() {
        Network activeNetwork;
        boolean z5;
        Z0.l lVar = (Z0.l) this.f3638m;
        activeNetwork = ((ConnectivityManager) lVar.get()).getActiveNetwork();
        if (activeNetwork != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f3636k = z5;
        try {
            ((ConnectivityManager) lVar.get()).registerDefaultNetworkCallback((androidx.work.impl.constraints.trackers.e) this.f3639n);
            return true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return false;
        }
    }

    public void c() {
        d.a((d) this.f3639n, this, false);
    }

    public File d() {
        File file;
        synchronized (((d) this.f3639n)) {
            try {
                c cVar = (c) this.f3637l;
                if (cVar.f3644f == this) {
                    if (!cVar.e) {
                        ((boolean[]) this.f3638m)[0] = true;
                    }
                    file = cVar.f3643d[0];
                    ((d) this.f3639n).f3645k.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public int[] e() {
        boolean z5;
        synchronized (this) {
            try {
                if (!this.f3636k) {
                    return null;
                }
                long[] jArr = (long[]) this.f3637l;
                int length = jArr.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length) {
                    int i8 = i7 + 1;
                    int i9 = 1;
                    if (jArr[i6] > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean[] zArr = (boolean[]) this.f3638m;
                    if (z5 != zArr[i7]) {
                        int[] iArr = (int[]) this.f3639n;
                        if (!z5) {
                            i9 = 2;
                        }
                        iArr[i7] = i9;
                    } else {
                        ((int[]) this.f3639n)[i7] = 0;
                    }
                    zArr[i7] = z5;
                    i6++;
                    i7 = i8;
                }
                this.f3636k = false;
                return (int[]) ((int[]) this.f3639n).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(int i6, long j6, Exception exc) {
        k(i6, j6, exc, null, null);
    }

    @Override // s1.g
    public Object get() {
        if (!this.f3636k) {
            i.a("Glide registry");
            this.f3636k = true;
            try {
                return e2.e.k((com.bumptech.glide.c) this.f3637l, (List) this.f3638m, (AppGlideModule) this.f3639n);
            } finally {
                this.f3636k = false;
                Trace.endSection();
            }
        }
        throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
    }

    public void h(int i6, long j6) {
        k(i6, j6, null, null, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0733hG
    public Iu i(int i6, C1219se c1219se, int[] iArr) {
        YF yf = new YF((C0863kG) this.f3637l);
        int i7 = ((int[]) this.f3639n)[i6];
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (i8 < c1219se.f14104a) {
            int i10 = i6;
            C1219se c1219se2 = c1219se;
            C0427aG c0427aG = new C0427aG(i10, c1219se2, i8, (C0601eG) this.f3638m, iArr[i8], this.f3636k, yf);
            int i11 = i9 + 1;
            int length = objArr.length;
            if (length < i11) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i11));
            }
            objArr[i9] = c0427aG;
            i8++;
            i9 = i11;
            i6 = i10;
            c1219se = c1219se2;
        }
        return AbstractC1191ru.l(i9, objArr);
    }

    public boolean j(A0 a02, C0946mB c0946mB) {
        boolean canBeSpatialized;
        boolean equals = "audio/eac3-joc".equals(a02.f7130m);
        int i6 = a02.f7143z;
        if (equals && i6 == 16) {
            i6 = 12;
        }
        int o5 = AbstractC1230sp.o(i6);
        if (o5 == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(o5);
        int i7 = a02.f7112A;
        if (i7 != -1) {
            channelMask.setSampleRate(i7);
        }
        canBeSpatialized = ((Spatializer) this.f3637l).canBeSpatialized((AudioAttributes) c0946mB.a().f7545l, channelMask.build());
        return canBeSpatialized;
    }

    public l k(int i6, long j6, Exception exc, String str, String str2) {
        if (!this.f3636k) {
            return ((l) this.f3639n).a((ExecutorService) this.f3638m, new C1189rs(0));
        }
        Context context = (Context) this.f3637l;
        C0459b4 x2 = C0633f4.x();
        String packageName = context.getPackageName();
        x2.e();
        C0633f4.D((C0633f4) x2.f8546l, packageName);
        x2.e();
        C0633f4.y((C0633f4) x2.f8546l, j6);
        int i7 = f3635o;
        x2.e();
        C0633f4.E((C0633f4) x2.f8546l, i7);
        if (exc != null) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            x2.e();
            C0633f4.z((C0633f4) x2.f8546l, stringWriter2);
            String name = exc.getClass().getName();
            x2.e();
            C0633f4.A((C0633f4) x2.f8546l, name);
        }
        if (str2 != null) {
            x2.e();
            C0633f4.B((C0633f4) x2.f8546l, str2);
        }
        if (str != null) {
            x2.e();
            C0633f4.C((C0633f4) x2.f8546l, str);
        }
        return ((l) this.f3639n).a((ExecutorService) this.f3638m, new h(i6, x2));
    }

    public b(K3 k32) {
        this.f3636k = false;
        this.f3637l = null;
        this.f3638m = null;
        this.f3639n = k32;
    }

    public /* synthetic */ b(C0863kG c0863kG, C0601eG c0601eG, boolean z5, int[] iArr) {
        this.f3637l = c0863kG;
        this.f3638m = c0601eG;
        this.f3636k = z5;
        this.f3639n = iArr;
    }

    public b(Object obj, C1421x3 c1421x3) {
        this.f3636k = false;
        this.f3637l = obj;
        this.f3638m = c1421x3;
        this.f3639n = null;
    }

    public b(Spatializer spatializer) {
        int immersiveAudioLevel;
        this.f3637l = spatializer;
        immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
        this.f3636k = immersiveAudioLevel != 0;
    }

    public b(com.bumptech.glide.c cVar, List list, AppGlideModule appGlideModule) {
        this.f3637l = cVar;
        this.f3638m = list;
        this.f3639n = appGlideModule;
    }

    public b(Z0.l lVar, s sVar) {
        this.f3639n = new androidx.work.impl.constraints.trackers.e(1, this);
        this.f3638m = lVar;
        this.f3637l = sVar;
    }

    public b(Context context, String str, p pVar, boolean z5) {
        I4.d.e(context, "context");
        I4.d.e(pVar, "callback");
        this.f3637l = context;
        this.f3638m = str;
        this.f3639n = pVar;
        this.f3636k = z5;
    }

    public b(int i6) {
        this.f3637l = new long[i6];
        this.f3638m = new boolean[i6];
        this.f3639n = new int[i6];
    }

    public b(d dVar, c cVar) {
        this.f3639n = dVar;
        this.f3637l = cVar;
        this.f3638m = cVar.e ? null : new boolean[dVar.f3651q];
    }
}
