package w3;

import android.graphics.Bitmap;

/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2179a {

    /* renamed from: a, reason: collision with root package name */
    public final int f24719a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f24720b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24721c;

    public C2179a(Bitmap bitmap, int i6, boolean z5) {
        this.f24719a = i6;
        this.f24720b = bitmap;
        this.f24721c = z5;
    }

    public final boolean a() {
        Bitmap bitmap;
        if ((this.f24719a & 33554432) != 0 && (bitmap = this.f24720b) != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if ((this.f24719a & 536870912) != 0) {
            return true;
        }
        return false;
    }
}
