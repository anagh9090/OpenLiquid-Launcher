package com.luutinhit.launcherios.themestudio;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20463k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20464l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f20465m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f20466n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f20467o;

    public /* synthetic */ c(Object obj, Bitmap bitmap, int i6, int i7, int i8) {
        this.f20463k = i8;
        this.f20467o = obj;
        this.f20464l = bitmap;
        this.f20465m = i6;
        this.f20466n = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20463k) {
            case 0:
                PopularThemesActivity popularThemesActivity = (PopularThemesActivity) this.f20467o;
                Bitmap bitmap = this.f20464l;
                int i6 = this.f20465m;
                int i7 = this.f20466n;
                if (popularThemesActivity.f20399i0) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                Bitmap bitmap2 = popularThemesActivity.f20378M;
                popularThemesActivity.f20378M = bitmap;
                popularThemesActivity.f20379N.setImageBitmap(bitmap);
                if (popularThemesActivity.f20376K != null) {
                    ImageView imageView = popularThemesActivity.f20379N;
                    if (imageView != null && imageView.getWidth() > 0) {
                        i6 = popularThemesActivity.f20379N.getWidth();
                    }
                    int i8 = i6;
                    ImageView imageView2 = popularThemesActivity.f20379N;
                    if (imageView2 != null && imageView2.getHeight() > 0) {
                        i7 = popularThemesActivity.f20379N.getHeight();
                    }
                    popularThemesActivity.f20376K.f(bitmap, 0, 0, i8, i7);
                }
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    return;
                }
                return;
            default:
                LiquidGlassView liquidGlassView = (LiquidGlassView) ((WeakReference) this.f20467o).get();
                Bitmap bitmap3 = this.f20464l;
                if (liquidGlassView != null && liquidGlassView.isAttachedToWindow()) {
                    liquidGlassView.R(bitmap3, 0, 0, true, this.f20465m, this.f20466n);
                    return;
                } else {
                    if (!bitmap3.isRecycled()) {
                        bitmap3.recycle();
                        return;
                    }
                    return;
                }
        }
    }
}
