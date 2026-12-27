package Z0;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.SystemClock;
import b1.C0217d;
import b1.InterfaceC0214a;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.A9;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1173rc;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0767i6;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.C1515z9;
import com.google.android.gms.internal.ads.D3;
import com.google.android.gms.internal.ads.D9;
import com.google.android.gms.internal.ads.E9;
import com.google.android.gms.internal.ads.G3;
import com.google.android.gms.internal.ads.G4;
import com.google.android.gms.internal.ads.I3;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class l implements D3, s1.g {

    /* renamed from: k, reason: collision with root package name */
    public volatile Object f4263k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f4264l;

    public /* synthetic */ l(Object obj) {
        this.f4264l = obj;
    }

    public InterfaceC0214a a() {
        File file;
        if (((InterfaceC0214a) this.f4263k) == null) {
            synchronized (this) {
                try {
                    if (((InterfaceC0214a) this.f4263k) == null) {
                        File cacheDir = ((K0.f) ((androidx.media.j) this.f4264l).f6352l).f1829l.getCacheDir();
                        C0217d c0217d = null;
                        if (cacheDir == null) {
                            file = null;
                        } else {
                            file = new File(cacheDir, "image_manager_disk_cache");
                        }
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            c0217d = new C0217d(file);
                        }
                        this.f4263k = c0217d;
                    }
                    if (((InterfaceC0214a) this.f4263k) == null) {
                        this.f4263k = new T1.j(27);
                    }
                } finally {
                }
            }
        }
        return (InterfaceC0214a) this.f4263k;
    }

    public Logger b() {
        Logger logger = (Logger) this.f4263k;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = (Logger) this.f4263k;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.f4264l);
                this.f4263k = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011b  */
    @Override // com.google.android.gms.internal.ads.D3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G3 f(I3 i32) {
        A9 a9;
        A9 a92;
        Map c6 = i32.c();
        int size = c6.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i6 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i7 = 0;
        for (Map.Entry entry : c6.entrySet()) {
            strArr[i7] = (String) entry.getKey();
            strArr2[i7] = (String) entry.getValue();
            i7++;
        }
        C1515z9 c1515z9 = new C1515z9(i32.f8693m, strArr, strArr2);
        A1.r rVar = A1.r.f67A;
        rVar.f75j.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            C0264Cd c0264Cd = new C0264Cd();
            C1049oj c1049oj = new C1049oj(this, c0264Cd, 6, objArr2 == true ? 1 : 0);
            E9 e9 = new E9(c0264Cd);
            Context context = (Context) this.f4264l;
            Looper e = rVar.f83r.e();
            int i8 = AbstractC1173rc.f13958a;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            this.f4263k = new C0767i6(166, c1049oj, e9, applicationContext, e);
            ((C0767i6) this.f4263k).n();
            D9 d9 = new D9((int) (objArr == true ? 1 : 0), (Object) c1515z9);
            C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
            W2.a a02 = At.a0(At.Z(c0264Cd, d9, c0250Ad), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14549Y3)).intValue(), TimeUnit.MILLISECONDS, AbstractC0257Bd.f7312d);
            a02.a(new G4(10, this), c0250Ad);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) a02.get();
            rVar.f75j.getClass();
            E.k("Http assets remote cache took " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
            Parcelable.Creator<A9> creator = A9.CREATOR;
            if (parcelFileDescriptor == null) {
                E1.k.e("File descriptor is empty, returning null.");
            } else {
                DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
                try {
                    try {
                        int readInt = dataInputStream.readInt();
                        byte[] bArr = new byte[readInt];
                        dataInputStream.readFully(bArr, 0, readInt);
                        a2.b.b(dataInputStream);
                        Parcel obtain = Parcel.obtain();
                        try {
                            obtain.unmarshall(bArr, 0, readInt);
                            obtain.setDataPosition(0);
                            A9 createFromParcel = creator.createFromParcel(obtain);
                            obtain.recycle();
                            a9 = createFromParcel;
                        } catch (Throwable th) {
                            obtain.recycle();
                            throw th;
                        }
                    } catch (IOException unused) {
                        E1.k.f();
                        a2.b.b(dataInputStream);
                    }
                    a92 = a9;
                    if (a92 != null) {
                        return null;
                    }
                    if (!a92.f7158k) {
                        if (a92.f7162o.length != a92.f7163p.length) {
                            return null;
                        }
                        HashMap hashMap = new HashMap();
                        while (true) {
                            String[] strArr3 = a92.f7162o;
                            if (i6 < strArr3.length) {
                                hashMap.put(strArr3[i6], a92.f7163p[i6]);
                                i6++;
                            } else {
                                return new G3(a92.f7160m, a92.f7161n, hashMap, G3.a(hashMap), a92.f7164q);
                            }
                        }
                    } else {
                        throw new Exception(a92.f7159l);
                    }
                } catch (Throwable th2) {
                    a2.b.b(dataInputStream);
                    throw th2;
                }
            }
            a9 = null;
            a92 = a9;
            if (a92 != null) {
            }
        } catch (InterruptedException | ExecutionException unused2) {
            A1.r.f67A.f75j.getClass();
            E.k("Http assets remote cache took " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
            return null;
        } catch (Throwable th3) {
            A1.r.f67A.f75j.getClass();
            E.k("Http assets remote cache took " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
            throw th3;
        }
    }

    @Override // s1.g
    public Object get() {
        if (this.f4263k == null) {
            synchronized (this) {
                try {
                    if (this.f4263k == null) {
                        Object obj = ((s1.g) this.f4264l).get();
                        s1.f.c(obj, "Argument must not be null");
                        this.f4263k = obj;
                    }
                } finally {
                }
            }
        }
        return this.f4263k;
    }

    public l(Class cls) {
        this.f4264l = cls.getName();
    }

    public l() {
        this.f4264l = new CopyOnWriteArraySet();
    }
}
