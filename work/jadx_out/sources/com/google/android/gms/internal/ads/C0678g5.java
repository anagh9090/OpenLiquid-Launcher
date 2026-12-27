package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.g5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0678g5 extends AbstractCallableC1159r5 {

    /* renamed from: s, reason: collision with root package name */
    public static final O4 f12236s = new O4(9);

    /* renamed from: r, reason: collision with root package name */
    public final Context f12237r;

    public C0678g5(X4 x42, C0677g4 c0677g4, int i6, Context context) {
        super(x42, "iz9pI8M74OdFMOjBXhk6CVKK/c29GtinDT3TfbuphLdYOSnoV+Rg8WuW9whaa7rD", "AMztxBQmasdCMrU1nlH2RhtlfSPsjcYFxTHFmKvCDYM=", c0677g4, i6, 27);
        this.f12237r = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:4:0x0010, B:6:0x0018, B:8:0x001e, B:13:0x002a, B:15:0x0034, B:18:0x00cf, B:19:0x00d5, B:35:0x0042, B:37:0x0060, B:38:0x0066, B:40:0x006c, B:43:0x0074, B:48:0x0080, B:50:0x0086, B:51:0x0089, B:53:0x008f, B:55:0x0095, B:61:0x009c, B:63:0x00bb, B:66:0x00c4, B:67:0x00cc), top: B:3:0x0010 }] */
    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        String str;
        boolean z5;
        C1510z4 c1510z4;
        boolean z6;
        boolean z7 = false;
        AtomicReference c6 = f12236s.c(this.f12237r.getPackageName());
        synchronized (c6) {
            try {
                C1510z4 c1510z42 = (C1510z4) c6.get();
                if (c1510z42 != null) {
                    String str2 = c1510z42.f15733c;
                    char[] cArr = Z4.f11109a;
                    if (str2 != null && !str2.isEmpty()) {
                        z6 = false;
                        if (!z6) {
                            if (!c1510z42.f15733c.equals("E")) {
                                if (!c1510z42.f15733c.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                                }
                                c1510z4 = (C1510z4) c6.get();
                            }
                        }
                    }
                    z6 = true;
                    if (!z6) {
                    }
                }
                char[] cArr2 = Z4.f11109a;
                C1161r7 c1161r7 = AbstractC1293u7.f14602h2;
                B1.r rVar = B1.r.f441d;
                Boolean bool = (Boolean) rVar.f444c.a(c1161r7);
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14597g2)).booleanValue()) {
                    str = c();
                } else {
                    str = null;
                }
                if (bool.booleanValue() && this.f13923k.f10910n) {
                    if (str != null && !str.isEmpty()) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        try {
                            Future future = this.f13923k.f10907k;
                            if (future != null) {
                                future.get();
                            }
                            C1115q4 c1115q4 = this.f13923k.f10906j;
                            if (c1115q4 != null && c1115q4.h0()) {
                                str = c1115q4.v0();
                            }
                        } catch (InterruptedException | ExecutionException unused) {
                        }
                        str = null;
                    }
                }
                C1510z4 c1510z43 = new C1510z4((String) this.f13927o.invoke(null, this.f12237r, Boolean.TRUE, str));
                String str3 = c1510z43.f15733c;
                if (str3 == null || str3.isEmpty()) {
                    z7 = true;
                }
                if (!z7) {
                    c1510z43.f15733c.equals("E");
                }
                c6.set(c1510z43);
                c1510z4 = (C1510z4) c6.get();
            } finally {
            }
        }
        synchronized (this.f13926n) {
            if (c1510z4 != null) {
                try {
                    C0677g4 c0677g4 = this.f13926n;
                    String str4 = c1510z4.f15733c;
                    c0677g4.e();
                    C1115q4.K0((C1115q4) c0677g4.f8546l, str4);
                    C0677g4 c0677g42 = this.f13926n;
                    long j6 = c1510z4.f15734d;
                    c0677g42.e();
                    C1115q4.z((C1115q4) c0677g42.f8546l, j6);
                    C0677g4 c0677g43 = this.f13926n;
                    String str5 = c1510z4.e;
                    c0677g43.e();
                    C1115q4.y((C1115q4) c0677g43.f8546l, str5);
                    C0677g4 c0677g44 = this.f13926n;
                    String str6 = c1510z4.f15735f;
                    c0677g44.e();
                    C1115q4.I((C1115q4) c0677g44.f8546l, str6);
                    C0677g4 c0677g45 = this.f13926n;
                    String str7 = c1510z4.g;
                    c0677g45.e();
                    C1115q4.J((C1115q4) c0677g45.f8546l, str7);
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.bw, com.google.android.gms.internal.ads.vv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.ads.s5] */
    public final String c() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            C1161r7 c1161r7 = AbstractC1293u7.f14609i2;
            B1.r rVar = B1.r.f441d;
            byte[] b2 = Z4.b((String) rVar.f444c.a(c1161r7));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(b2)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(Z4.b((String) rVar.f444c.a(AbstractC1293u7.f14615j2)))));
            }
            Context context = this.f12237r;
            String packageName = context.getPackageName();
            this.f13923k.getClass();
            if (Build.VERSION.SDK_INT > 30 || Build.VERSION.CODENAME.equals("S")) {
                final ?? obj = new Object();
                context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new PackageManager.OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.s5
                    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
                    public final void onChecksumsReady(List list) {
                        int type;
                        byte[] value;
                        C0494bw c0494bw = C0494bw.this;
                        if (list == null) {
                            c0494bw.f(null);
                            return;
                        }
                        try {
                            int size = list.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                ApkChecksum e = M0.b.e(list.get(i6));
                                type = e.getType();
                                if (type == 8) {
                                    value = e.getValue();
                                    char[] cArr = Z4.f11109a;
                                    int length = value.length;
                                    char[] cArr2 = new char[length + length];
                                    for (int i7 = 0; i7 < value.length; i7++) {
                                        byte b6 = value[i7];
                                        char[] cArr3 = Z4.f11109a;
                                        int i8 = i7 + i7;
                                        cArr2[i8] = cArr3[(b6 & 255) >>> 4];
                                        cArr2[i8 + 1] = cArr3[b6 & 15];
                                    }
                                    c0494bw.f(new String(cArr2));
                                    return;
                                }
                            }
                            c0494bw.f(null);
                        } catch (Throwable unused) {
                            c0494bw.f(null);
                        }
                    }
                });
                return (String) obj.get();
            }
            return null;
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}
