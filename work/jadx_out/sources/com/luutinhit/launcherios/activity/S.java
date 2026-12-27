package com.luutinhit.launcherios.activity;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.wallpaper.LiquidGlassCircleButton;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import q1.InterfaceC2024c;

/* loaded from: classes.dex */
public final class S extends p1.b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f19919n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19920o;

    public S(WallpaperActivity wallpaperActivity, int i6) {
        this.f19920o = wallpaperActivity;
        this.f19919n = i6;
    }

    @Override // p1.b, p1.f
    public final void d(Drawable drawable) {
        if (!this.f19920o.f20014x0 && this.f19919n == this.f19920o.f20007q0.get()) {
            this.f19920o.W();
            Toast.makeText(this.f19920o, R.string.wallpaper_load_failed_toast, 0).show();
            this.f19920o.X();
        }
    }

    @Override // p1.f
    public final void e(Object obj, InterfaceC2024c interfaceC2024c) {
        Bitmap bitmap = (Bitmap) obj;
        if (!this.f19920o.f20014x0 && this.f19919n == this.f19920o.f20007q0.get() && !bitmap.isRecycled()) {
            WallpaperActivity wallpaperActivity = this.f19920o;
            LiquidGlassCircleButton liquidGlassCircleButton = wallpaperActivity.f19999i0;
            if (liquidGlassCircleButton != null) {
                liquidGlassCircleButton.R(bitmap, 0, 0, false, bitmap.getWidth(), bitmap.getHeight());
            }
            LiquidGlassCircleButton liquidGlassCircleButton2 = wallpaperActivity.f20000j0;
            if (liquidGlassCircleButton2 != null) {
                liquidGlassCircleButton2.R(bitmap, 0, 0, false, bitmap.getWidth(), bitmap.getHeight());
            }
            this.f19920o.f19998h0.setImageBitmap(bitmap);
            this.f19920o.f19998h0.post(new G.l(this.f19919n, 4, this));
            this.f19920o.W();
        }
    }

    @Override // p1.f
    public final void j(Drawable drawable) {
        int i6 = WallpaperActivity.f19971E0;
        WallpaperActivity wallpaperActivity = this.f19920o;
        wallpaperActivity.P();
        WallpaperCropView wallpaperCropView = wallpaperActivity.f19998h0;
        if (wallpaperCropView != null) {
            wallpaperCropView.setImageBitmap(null);
        }
    }
}
