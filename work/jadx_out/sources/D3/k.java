package D3;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.os.Build;
import android.view.animation.PathInterpolator;
import com.luutinhit.launcher6.editscreen.CustomizeDarkModeSwitchView;
import com.luutinhit.launcher6.editscreen.CustomizeOptionTileView;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.RealTimePreviewCanvasView;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperRenderer;
import com.luutinhit.weather.WeatherActivity;
import p3.C2011f;
import w3.W;
import w3.a0;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f920k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f921l;

    public /* synthetic */ k(int i6, Object obj) {
        this.f920k = i6;
        this.f921l = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f921l;
        switch (this.f920k) {
            case 0:
                s sVar = (s) obj;
                sVar.getClass();
                sVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                SearchViewLayout searchViewLayout = (SearchViewLayout) obj;
                if (searchViewLayout.f20355k == L3.f.f2065m && Build.VERSION.SDK_INT >= 31) {
                    searchViewLayout.f20358n.pullDetector.g(searchViewLayout.getAlpha());
                    return;
                }
                return;
            case 2:
                R3.f fVar = (R3.f) obj;
                fVar.getClass();
                fVar.f2954v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fVar.invalidate();
                return;
            case 3:
                int i6 = RealTimePreviewCanvasView.f20593E0;
                RealTimePreviewCanvasView realTimePreviewCanvasView = (RealTimePreviewCanvasView) obj;
                realTimePreviewCanvasView.getClass();
                realTimePreviewCanvasView.f20633l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                realTimePreviewCanvasView.invalidate();
                return;
            case 4:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) obj;
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f6 = wallpaperCropView.f20722A;
                    float a6 = a0.a(wallpaperCropView.f20723B, f6, floatValue, f6);
                    float max = a6 / Math.max(1.0E-4f, wallpaperCropView.f20726E);
                    wallpaperCropView.f20726E = a6;
                    wallpaperCropView.f20729k.postScale(max, max, wallpaperCropView.f20724C, wallpaperCropView.f20725D);
                    wallpaperCropView.d();
                    wallpaperCropView.g();
                    wallpaperCropView.invalidate();
                    return;
                }
                return;
            case 5:
                int i7 = ThemeStudioActivity.f20401L0;
                ((ThemeStudioActivity) obj).R();
                return;
            case 6:
                com.luutinhit.wallpaper.livewallpaper.d dVar = (com.luutinhit.wallpaper.livewallpaper.d) obj;
                dVar.getClass();
                valueAnimator.getAnimatedValue();
                LiveWallpaperRenderer liveWallpaperRenderer = dVar.f20764q;
                if (liveWallpaperRenderer != null) {
                    liveWallpaperRenderer.setBiasRange(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    return;
                }
                return;
            case 7:
                int i8 = WeatherActivity.f20788g0;
                ((ClipDrawable) obj).setLevel(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 8:
                PathInterpolator pathInterpolator = CustomizeDarkModeSwitchView.f18038I;
                CustomizeDarkModeSwitchView customizeDarkModeSwitchView = (CustomizeDarkModeSwitchView) obj;
                customizeDarkModeSwitchView.getClass();
                customizeDarkModeSwitchView.f18061y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                customizeDarkModeSwitchView.invalidate();
                return;
            case 9:
                PathInterpolator pathInterpolator2 = CustomizeOptionTileView.f18082G;
                CustomizeOptionTileView customizeOptionTileView = (CustomizeOptionTileView) obj;
                customizeOptionTileView.getClass();
                customizeOptionTileView.f18087E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                customizeOptionTileView.invalidate();
                return;
            case 10:
                C2011f.G(((C2011f) obj).f23681k);
                return;
            default:
                W w5 = (W) obj;
                float alpha = w5.f24715m.getAlpha();
                if (w5.f24716n) {
                    w5.g(alpha);
                    return;
                } else {
                    w5.f24714l.showFolderBlurBackground(alpha);
                    return;
                }
        }
    }
}
