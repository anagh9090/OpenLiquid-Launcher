package V0;

import java.io.File;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3640a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f3641b;

    /* renamed from: c, reason: collision with root package name */
    public final File[] f3642c;

    /* renamed from: d, reason: collision with root package name */
    public final File[] f3643d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public b f3644f;
    public final /* synthetic */ d g;

    public c(d dVar, String str) {
        this.g = dVar;
        this.f3640a = str;
        int i6 = dVar.f3651q;
        this.f3641b = new long[i6];
        this.f3642c = new File[i6];
        this.f3643d = new File[i6];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i7 = 0; i7 < dVar.f3651q; i7++) {
            sb.append(i7);
            File[] fileArr = this.f3642c;
            String sb2 = sb.toString();
            File file = dVar.f3645k;
            fileArr[i7] = new File(file, sb2);
            sb.append(".tmp");
            this.f3643d[i7] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j6 : this.f3641b) {
            sb.append(' ');
            sb.append(j6);
        }
        return sb.toString();
    }
}
