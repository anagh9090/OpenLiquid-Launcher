package B0;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.D2;
import com.luutinhit.launcher6.DotsView;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.FolderPagedView;
import com.luutinhit.launcher6.G2;
import com.luutinhit.launcher6.H0;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.M;
import com.luutinhit.launcher6.O2;
import com.luutinhit.launcher6.PageIndicatorSpotlight;
import com.luutinhit.launcher6.RunnableC1672y1;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import t3.C2133c;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import w3.W;

/* loaded from: classes.dex */
public final class l extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f243k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f244l;

    public /* synthetic */ l(int i6, Object obj) {
        this.f243k = i6;
        this.f244l = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f243k) {
            case 1:
                D1.l lVar = (D1.l) this.f244l;
                lVar.setEnabled(true);
                lVar.f870k.setEnabled(true);
                return;
            case 8:
                ((H0) this.f244l).f16959L = true;
                return;
            case 9:
                Hotseat hotseat = (Hotseat) this.f244l;
                if (hotseat.f17048g1 == animator) {
                    hotseat.f17048g1 = null;
                }
                hotseat.k0();
                return;
            case 11:
                D2 d22 = (D2) this.f244l;
                if (d22.f16693q) {
                    d22.f16693q = false;
                    d22.k();
                    return;
                }
                return;
            case 13:
                V2 v22 = (V2) this.f244l;
                if (v22.f17389A == animator) {
                    v22.f17389A = null;
                }
                v22.d();
                return;
            case 15:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f244l;
                actionBarOverlayLayout.f5082G = null;
                actionBarOverlayLayout.f5097u = false;
                return;
            case 16:
                ((C2133c) this.f244l).f24136k = true;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TimeInterpolator g22;
        DotsView dotsView;
        L3.f fVar = L3.f.f2066n;
        Object obj = this.f244l;
        switch (this.f243k) {
            case 0:
                ((o) obj).q();
                animator.removeListener(this);
                return;
            case 1:
                D1.l lVar = (D1.l) obj;
                lVar.setEnabled(true);
                lVar.f870k.setEnabled(true);
                return;
            case 2:
                H2.i iVar = (H2.i) obj;
                iVar.f1493r = 0;
                iVar.f1487l = null;
                return;
            case 3:
                g2.e eVar = (g2.e) obj;
                if (((ValueAnimator) eVar.f21498m) == animator) {
                    eVar.f21498m = null;
                    return;
                }
                return;
            case 4:
                SearchViewLayout searchViewLayout = (SearchViewLayout) obj;
                if (searchViewLayout.f20355k == L3.f.f2065m) {
                    searchViewLayout.f20355k = fVar;
                    searchViewLayout.D();
                    NestedScrollView nestedScrollView = searchViewLayout.f20341G;
                    if (nestedScrollView != null) {
                        nestedScrollView.scrollTo(0, 0);
                    }
                    searchViewLayout.setVisibility(8);
                    M3.k kVar = searchViewLayout.f20345K;
                    if (kVar != null) {
                        kVar.f2163u.filter(null);
                    }
                    InputMethodManager inputMethodManager = searchViewLayout.f20348N;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(searchViewLayout.getWindowToken(), 0);
                    }
                    searchViewLayout.f20361q.clearFocus();
                    if (Build.VERSION.SDK_INT >= 31) {
                        searchViewLayout.f20358n.pullDetector.b();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                T2.p pVar = (T2.p) obj;
                pVar.f3257c.setChecked(pVar.f3248m);
                pVar.f3254s.start();
                return;
            case 6:
                ((ExpandableTransformationBehavior) obj).f16466b = null;
                return;
            case 7:
            case 10:
            default:
                super.onAnimationEnd(animator);
                return;
            case 8:
                H0 h02 = (H0) obj;
                if (h02.f16951H == animator) {
                    h02.f16951H = null;
                }
                boolean z5 = h02.f16959L;
                Folder folder = h02.f16966O0;
                if (z5) {
                    if (!h02.f16961M) {
                        h02.i();
                        h02.p(false);
                        h02.n();
                        h02.m(!h02.f16963N);
                        if (!h02.f16963N) {
                            h02.j(true);
                            FolderPagedView folderPagedView = folder.f16875u;
                            if (folderPagedView != null) {
                                folderPagedView.B0();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                h02.i();
                h02.p(false);
                if (h02.f16963N) {
                    h02.a(0.0f);
                    folder.K(true);
                    return;
                }
                h02.a(1.0f);
                h02.q(false);
                h02.s(1.0f, true);
                h02.n();
                h02.m(false);
                FolderIcon folderIcon = folder.f16874t;
                if (folderIcon != null) {
                    folderIcon.setAlpha(0.0f);
                    folder.f16874t.setVisibility(4);
                    ViewParent parent = folder.getParent();
                    if (parent instanceof DragLayer) {
                        ((DragLayer) parent).invalidateExcludedIconOverlay();
                    }
                }
                LiquidGlassView liquidGlassView = folder.f16876v;
                if (liquidGlassView != null && liquidGlassView.B()) {
                    folder.f16876v.q();
                }
                h02.j(true);
                folder.f16844M = 2;
                folder.f16875u.B0();
                View e = folder.f16875u.getCurrentCellLayout().f16637M.e(0, 0);
                if (e != null) {
                    e.requestFocus();
                }
                if (h02.f16971T) {
                    ViewPropertyAnimator translationX = folder.f16840I.animate().withLayer().setDuration(633L).translationX(0.0f);
                    boolean z6 = f3.f18258k;
                    Launcher launcher = folder.f16871q;
                    if (z6) {
                        g22 = AnimationUtils.loadInterpolator(launcher, R.interpolator.fast_out_slow_in);
                    } else {
                        g22 = new G2();
                    }
                    translationX.setInterpolator(g22);
                    PageIndicatorSpotlight pageIndicatorSpotlight = folder.f16875u.f16918L0;
                    if (pageIndicatorSpotlight != null && (dotsView = pageIndicatorSpotlight.f17279P0) != null) {
                        dotsView.animate().cancel();
                        pageIndicatorSpotlight.f17279P0.animate().withLayer().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(4.9f)).setDuration(400L).setStartDelay(300L).start();
                    }
                    if (h02.f16972U) {
                        folder.f16873s.h(4, launcher, true);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                Hotseat hotseat = (Hotseat) obj;
                if (hotseat.f17048g1 == animator) {
                    hotseat.f17048g1 = null;
                }
                hotseat.k0();
                return;
            case 11:
                D2 d22 = (D2) obj;
                if (d22.f16693q) {
                    d22.f16693q = false;
                    d22.k();
                    return;
                }
                return;
            case 12:
                O2 o22 = (O2) obj;
                int i6 = o22.f17251q0 - 1;
                o22.f17251q0 = i6;
                RunnableC1672y1 runnableC1672y1 = o22.f17253r0;
                if (runnableC1672y1 != null && i6 == 0) {
                    runnableC1672y1.run();
                    o22.f17253r0 = null;
                    return;
                }
                return;
            case 13:
                V2 v22 = (V2) obj;
                if (v22.f17389A == animator) {
                    v22.f17389A = null;
                }
                v22.d();
                return;
            case 14:
                WallpaperActivity wallpaperActivity = (WallpaperActivity) obj;
                ConstraintLayout constraintLayout = wallpaperActivity.f19997g0;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                WallpaperCropView wallpaperCropView = wallpaperActivity.f19998h0;
                if (wallpaperCropView != null) {
                    wallpaperCropView.setImageBitmap(null);
                }
                wallpaperActivity.c0();
                return;
            case 15:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f5082G = null;
                actionBarOverlayLayout.f5097u = false;
                return;
            case 16:
                C2133c c2133c = (C2133c) obj;
                if (c2133c.g == animator) {
                    c2133c.g = null;
                }
                if (!c2133c.f24136k) {
                    boolean z7 = c2133c.f24137l;
                    SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = c2133c.f24127F;
                    if (z7) {
                        int i7 = SharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24152A1;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.l0();
                        return;
                    } else {
                        c2133c.c(1.0f);
                        c2133c.i();
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.q();
                        return;
                    }
                }
                return;
            case 17:
                ((HideBottomViewOnScrollBehavior) obj).f16050c = null;
                return;
            case 18:
                W w5 = (W) obj;
                if (Build.VERSION.SDK_INT >= 31) {
                    w5.b();
                }
                SearchViewLayout searchViewLayout2 = w5.f24715m;
                if (searchViewLayout2 != null && searchViewLayout2.f20355k != fVar) {
                    searchViewLayout2.f20355k = fVar;
                    Handler handler = searchViewLayout2.f20347M;
                    if (handler != null) {
                        handler.removeCallbacks(searchViewLayout2.f20351Q);
                        handler.removeCallbacks(searchViewLayout2.f20352R);
                    }
                    searchViewLayout2.A();
                    searchViewLayout2.D();
                    NestedScrollView nestedScrollView2 = searchViewLayout2.f20341G;
                    if (nestedScrollView2 != null) {
                        nestedScrollView2.scrollTo(0, 0);
                    }
                    searchViewLayout2.f20361q.removeTextChangedListener(searchViewLayout2.f20353S);
                    searchViewLayout2.f20361q.setText("");
                    searchViewLayout2.F(false);
                    searchViewLayout2.G(true);
                    InputMethodManager inputMethodManager2 = searchViewLayout2.f20348N;
                    if (inputMethodManager2 != null) {
                        inputMethodManager2.hideSoftInputFromWindow(searchViewLayout2.getWindowToken(), 0);
                    }
                    LinearLayout linearLayout = searchViewLayout2.f20339E;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    searchViewLayout2.f20364t.setVisibility(8);
                    searchViewLayout2.f20365u.setVisibility(8);
                    searchViewLayout2.setVisibility(8);
                    M3.k kVar2 = searchViewLayout2.f20345K;
                    if (kVar2 != null) {
                        kVar2.f2163u.filter(null);
                    }
                    L3.e eVar2 = searchViewLayout2.f20346L;
                    if (eVar2 != null) {
                        eVar2.onSearchViewClosed(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f243k) {
            case 7:
                M m5 = (M) this.f244l;
                m5.f17161d = 0.0f;
                m5.e = 0.0f;
                m5.g = m5.f17166k.getChildrenScale();
                m5.f17164i = true;
                return;
            default:
                super.onAnimationRepeat(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f243k) {
            case 1:
                D1.l lVar = (D1.l) this.f244l;
                lVar.setEnabled(false);
                lVar.f870k.setEnabled(false);
                return;
            case 2:
                H2.i iVar = (H2.i) this.f244l;
                iVar.f1494s.a(0, false);
                iVar.f1493r = 2;
                iVar.f1487l = animator;
                return;
            case 10:
                C1553a2 c1553a2 = (C1553a2) this.f244l;
                c1553a2.f17553D = true;
                c1553a2.getWidth();
                c1553a2.getHeight();
                c1553a2.setPivotX(c1553a2.getWidth() / 2.0f);
                c1553a2.setPivotY(c1553a2.getHeight() / 2.0f);
                super.onAnimationStart(animator);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
