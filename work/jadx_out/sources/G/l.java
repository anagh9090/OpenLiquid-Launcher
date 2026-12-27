package G;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.luutinhit.launcher6.PageIndicatorSpotlight;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.S;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1236k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f1237l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1238m;

    public /* synthetic */ l(int i6, int i7, Object obj) {
        this.f1236k = i7;
        this.f1238m = obj;
        this.f1237l = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextViewCustomFont textViewCustomFont;
        WallpaperCropView wallpaperCropView;
        Bitmap bitmap;
        switch (this.f1236k) {
            case 0:
                ((b) this.f1238m).i(this.f1237l);
                return;
            case 1:
                int i6 = PageIndicatorSpotlight.f17278e1;
                PageIndicatorSpotlight pageIndicatorSpotlight = (PageIndicatorSpotlight) this.f1238m;
                if (this.f1237l == pageIndicatorSpotlight.f17284V0 && (textViewCustomFont = pageIndicatorSpotlight.f17280Q0) != null) {
                    textViewCustomFont.setAlpha(1.0f);
                    pageIndicatorSpotlight.f17280Q0.setVisibility(0);
                    return;
                }
                return;
            case 2:
                int i7 = BatteryWidget.f18522I1;
                BatteryWidget batteryWidget = (BatteryWidget) this.f1238m;
                if (batteryWidget.isAttachedToWindow()) {
                    batteryWidget.S0(this.f1237l);
                    return;
                }
                return;
            case 3:
                ((ImageView) this.f1238m).setImageResource(this.f1237l);
                return;
            default:
                S s4 = (S) this.f1238m;
                int i8 = this.f1237l;
                if (!s4.f19920o.f20014x0 && i8 == s4.f19920o.f20007q0.get() && s4.f19920o.Y() && (bitmap = (wallpaperCropView = s4.f19920o.f19998h0).f20736r) != null && !bitmap.isRecycled()) {
                    if (!wallpaperCropView.f20740v && wallpaperCropView.getWidth() > 0 && wallpaperCropView.getHeight() > 0) {
                        wallpaperCropView.e(wallpaperCropView.getWidth(), wallpaperCropView.getHeight());
                    }
                    wallpaperCropView.g();
                    return;
                }
                return;
        }
    }
}
