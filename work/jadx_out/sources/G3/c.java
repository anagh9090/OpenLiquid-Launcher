package G3;

import android.graphics.Bitmap;
import android.net.Uri;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f1302a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f1303b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1304c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1305d;
    public final Exception e;

    public c(Uri uri, Bitmap bitmap, int i6, int i7) {
        this.f1302a = uri;
        this.f1303b = bitmap;
        this.f1304c = i6;
        this.f1305d = i7;
        this.e = null;
    }

    public c(Uri uri, Exception exc) {
        this.f1302a = uri;
        this.f1303b = null;
        this.f1304c = 0;
        this.f1305d = 0;
        this.e = exc;
    }
}
