package E3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.wallpaper.SmoothFrameLayout;
import java.util.ArrayList;
import java.util.List;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class t extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final Context f1181n;

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f1182o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f1183p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final Animation f1184q;

    /* renamed from: r, reason: collision with root package name */
    public final int f1185r;

    /* renamed from: s, reason: collision with root package name */
    public final int f1186s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1187t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1188u;

    /* renamed from: v, reason: collision with root package name */
    public WallpaperActivity f1189v;

    public t(WallpaperActivity wallpaperActivity, int i6, int i7) {
        this.f1181n = wallpaperActivity.getApplicationContext();
        this.f1182o = LayoutInflater.from(wallpaperActivity);
        this.f1184q = AnimationUtils.loadAnimation(wallpaperActivity, R.anim.ios_spinner_rotate);
        int max = Math.max(160, Math.min(480, Math.max(Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, i6 - (i7 * 4)) / 3));
        this.f1185r = max;
        this.f1186s = Math.round(max * 1.7777778f);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f1183p.size() + 1 + (this.f1188u ? 1 : 0);
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (!this.f1188u || i6 != this.f1183p.size() + 1) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bumptech.glide.p, i1.b] */
    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        int i7;
        int i8;
        com.bumptech.glide.l lVar;
        int i9;
        int i10;
        int i11;
        boolean z5 = e0Var instanceof q;
        Context context = this.f1181n;
        if (z5) {
            q qVar = (q) e0Var;
            if (this.f1187t) {
                i9 = R.color.wallpaper_add_fill_dark;
            } else {
                i9 = R.color.wallpaper_add_fill_light;
            }
            int l2 = android.support.v4.media.session.i.l(context, i9);
            if (this.f1187t) {
                i10 = R.color.wallpaper_add_stroke_dark;
            } else {
                i10 = R.color.wallpaper_add_stroke_light;
            }
            int l5 = android.support.v4.media.session.i.l(context, i10);
            if (this.f1187t) {
                i11 = R.color.wallpaper_add_icon_dark;
            } else {
                i11 = R.color.wallpaper_add_icon_light;
            }
            int l6 = android.support.v4.media.session.i.l(context, i11);
            SmoothFrameLayout smoothFrameLayout = qVar.f1174E;
            smoothFrameLayout.setFillColor(l2);
            smoothFrameLayout.setStrokeColor(l5);
            android.support.v4.media.session.i.H(qVar.f1175F, ColorStateList.valueOf(l6));
            return;
        }
        if (e0Var instanceof r) {
            AppCompatImageView appCompatImageView = ((r) e0Var).f1177E;
            if (appCompatImageView.getAnimation() == null) {
                appCompatImageView.startAnimation(this.f1184q);
                return;
            }
            return;
        }
        if (e0Var instanceof s) {
            s sVar = (s) e0Var;
            int i12 = i6 - 1;
            if (i12 >= 0) {
                ArrayList arrayList = this.f1183p;
                if (i12 < arrayList.size()) {
                    if (this.f1187t) {
                        i7 = R.color.wallpaper_item_placeholder_dark;
                    } else {
                        i7 = R.color.wallpaper_item_placeholder_light;
                    }
                    int l7 = android.support.v4.media.session.i.l(context, i7);
                    if (this.f1187t) {
                        i8 = R.color.wallpaper_item_border_dark;
                    } else {
                        i8 = R.color.wallpaper_item_border_light;
                    }
                    int l8 = android.support.v4.media.session.i.l(context, i8);
                    SmoothFrameLayout smoothFrameLayout2 = sVar.f1178E;
                    smoothFrameLayout2.setFillColor(l7);
                    smoothFrameLayout2.setStrokeColor(l8);
                    S3.c cVar = (S3.c) arrayList.get(i12);
                    cVar.getClass();
                    X0.a aVar = X0.a.f4034l;
                    String str = cVar.f3091c;
                    if (str != null) {
                        com.bumptech.glide.l s4 = com.bumptech.glide.c.c(context).c(context).s(str);
                        int i13 = this.f1186s;
                        int i14 = this.f1185r;
                        String str2 = cVar.f3092d;
                        if (str2 != null) {
                            lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.c(context).c(context).s(str2).o(aVar)).x(i14, i13)).d();
                        } else {
                            lVar = null;
                        }
                        com.bumptech.glide.l lVar2 = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) s4.R(lVar).o(aVar)).i(Z0.k.f4258b)).x(i14, i13);
                        ?? pVar = new com.bumptech.glide.p();
                        pVar.f6903k = new androidx.media.j(17, false);
                        ((com.bumptech.glide.l) lVar2.a0(pVar).d()).S(sVar.f1179F);
                    }
                }
            }
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        LayoutInflater layoutInflater = this.f1182o;
        if (i6 == 0) {
            return new q(this, layoutInflater.inflate(R.layout.item_wallpaper_add, viewGroup, false));
        }
        if (i6 == 2) {
            return new r(layoutInflater.inflate(R.layout.item_wallpaper_loading_footer, viewGroup, false));
        }
        return new s(this, layoutInflater.inflate(R.layout.recyclerview_wallpaper_item, viewGroup, false));
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        if (e0Var instanceof s) {
            s sVar = (s) e0Var;
            com.bumptech.glide.c.g(this.f1181n).n(sVar.f1179F);
            sVar.f1179F.setImageDrawable(null);
        } else if (e0Var instanceof r) {
            ((r) e0Var).f1177E.clearAnimation();
        }
    }

    public final void s(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f1183p;
        int size = arrayList.size() + 1;
        arrayList.addAll(list);
        this.f23586k.e(size, list.size());
    }

    public final void t(ArrayList arrayList) {
        this.f1188u = false;
        ArrayList arrayList2 = this.f1183p;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        f();
    }

    public final void u(boolean z5) {
        if (this.f1188u == z5) {
            return;
        }
        int size = this.f1183p.size() + 1;
        this.f1188u = z5;
        if (z5) {
            this.f23586k.e(size, 1);
        } else {
            h(size);
        }
    }
}
