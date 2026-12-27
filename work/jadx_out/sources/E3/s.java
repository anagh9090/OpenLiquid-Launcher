package E3;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.S;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.wallpaper.SmoothFrameLayout;
import g1.C1765n;
import java.util.ArrayList;
import r0.e0;

/* loaded from: classes.dex */
public final class s extends e0 implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final SmoothFrameLayout f1178E;

    /* renamed from: F, reason: collision with root package name */
    public final AppCompatImageView f1179F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ t f1180G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, View view) {
        super(view);
        this.f1180G = tVar;
        this.f1178E = (SmoothFrameLayout) view.findViewById(R.id.smooth_wallpaper_card);
        this.f1179F = (AppCompatImageView) view.findViewById(R.id.imageview_wallpaper_item);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int h6 = h();
        t tVar = this.f1180G;
        if (tVar.f1189v != null && h6 > 0) {
            int i6 = h6 - 1;
            ArrayList arrayList = tVar.f1183p;
            if (i6 < arrayList.size()) {
                WallpaperActivity wallpaperActivity = tVar.f1189v;
                S3.c cVar = (S3.c) arrayList.get(i6);
                if (wallpaperActivity.f0) {
                    wallpaperActivity.V();
                }
                int incrementAndGet = wallpaperActivity.f20007q0.incrementAndGet();
                wallpaperActivity.P();
                wallpaperActivity.O();
                com.bumptech.glide.l lVar = null;
                wallpaperActivity.f19998h0.setImageBitmap(null);
                wallpaperActivity.b0();
                wallpaperActivity.a0();
                int min = Math.min(3840, Math.max(2560, Math.round(Math.max(wallpaperActivity.f19980O, wallpaperActivity.f19981P) * 1.6f)));
                S s4 = new S(wallpaperActivity, incrementAndGet);
                wallpaperActivity.f20011u0 = s4;
                cVar.getClass();
                X0.a aVar = X0.a.f4033k;
                String str = cVar.f3091c;
                String str2 = cVar.f3092d;
                if (str2 == null) {
                    str2 = str;
                }
                com.bumptech.glide.l Y5 = com.bumptech.glide.c.g(wallpaperActivity.f19976K).l().Y(str2);
                if (str != null) {
                    lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(wallpaperActivity.f19976K).l().Y(str).o(aVar)).m(C1765n.f21455b)).x(min, min);
                }
                com.bumptech.glide.l lVar2 = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) Y5.R(lVar).i(Z0.k.f4258b)).o(aVar)).m(C1765n.f21455b)).x(min, min);
                lVar2.T(s4, lVar2);
            }
        }
    }
}
