package com.luutinhit.launcherios.activity;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final /* synthetic */ class w implements View.OnLayoutChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20093k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f20094l;

    public /* synthetic */ w(BaseActivity baseActivity, int i6) {
        this.f20093k = i6;
        this.f20094l = baseActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        switch (this.f20093k) {
            case 0:
                LiquidGlassConfigActivity liquidGlassConfigActivity = (LiquidGlassConfigActivity) this.f20094l;
                if (!liquidGlassConfigActivity.f19857f1) {
                    if (!liquidGlassConfigActivity.f19806A0.f20204r) {
                        if (liquidGlassConfigActivity.f19831R0 != null && liquidGlassConfigActivity.f19883x0.getHeight() > 0) {
                            liquidGlassConfigActivity.f19831R0.setCornerRadius(liquidGlassConfigActivity.f19883x0.getHeight() * 0.5f);
                            return;
                        }
                        return;
                    }
                    if (liquidGlassConfigActivity.N()) {
                        liquidGlassConfigActivity.T(liquidGlassConfigActivity.f19807B0.getProgress());
                        return;
                    }
                    return;
                }
                return;
            default:
                int i14 = i9 - i7;
                WallpaperActivity wallpaperActivity = (WallpaperActivity) this.f20094l;
                if (i14 <= 0) {
                    int i15 = WallpaperActivity.f19971E0;
                    wallpaperActivity.getClass();
                    return;
                }
                ViewGroup.LayoutParams layoutParams = wallpaperActivity.f19985T.getLayoutParams();
                if (layoutParams != null && layoutParams.height != i14) {
                    layoutParams.height = i14;
                    wallpaperActivity.f19985T.setLayoutParams(layoutParams);
                }
                if (wallpaperActivity.f19983R.getPaddingTop() != i14) {
                    RecyclerView recyclerView = wallpaperActivity.f19983R;
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), i14, wallpaperActivity.f19983R.getPaddingRight(), wallpaperActivity.f19983R.getPaddingBottom());
                    wallpaperActivity.F();
                    return;
                }
                return;
        }
    }
}
