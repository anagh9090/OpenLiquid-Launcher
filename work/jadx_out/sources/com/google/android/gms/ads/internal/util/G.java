package com.google.android.gms.ads.internal.util;

import O.S;
import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget;
import com.luutinhit.launcher6.testing.MemoryDumpActivity;
import com.luutinhit.launcher6.util.CustomIconView;
import com.luutinhit.launcherios.activity.AnimationsActivity;
import com.luutinhit.launcherios.activity.LiquidGlassConfigActivity;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperRenderer;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperService;
import h.C1778e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m.C1909d0;
import m.C1922k;
import o.C1975b;
import r0.AbstractC2057L;
import r0.C2074i;
import r0.C2084s;
import r0.e0;
import s0.AbstractC2106h;
import s0.C2107i;
import w3.C2194p;
import x0.C2223c;
import x0.C2230j;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6964k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6965l;

    public /* synthetic */ G(int i6, Object obj) {
        this.f6964k = i6;
        this.f6965l = obj;
    }

    private final void b() {
        synchronized (((r2.i) this.f6965l).f23890l) {
            r2.i iVar = (r2.i) ((r2.i) this.f6965l).f23891m;
            if (iVar != null) {
                ((r2.l) iVar.f23891m).i();
            }
        }
    }

    private final void c() {
        Set set;
        ReentrantReadWriteLock.ReadLock readLock = ((C2107i) this.f6965l).f23928a.f23960h.readLock();
        I4.d.d(readLock, "readWriteLock.readLock()");
        readLock.lock();
        try {
            try {
            } finally {
                readLock.unlock();
                ((C2107i) this.f6965l).getClass();
            }
        } catch (SQLiteException unused) {
            set = w4.r.f24947k;
        } catch (IllegalStateException unused2) {
            set = w4.r.f24947k;
        }
        if (!((C2107i) this.f6965l).a()) {
            return;
        }
        if (!((C2107i) this.f6965l).e.compareAndSet(true, false)) {
            return;
        }
        if (((C2107i) this.f6965l).f23928a.g().v().y()) {
            return;
        }
        C2223c v5 = ((C2107i) this.f6965l).f23928a.g().v();
        v5.c();
        try {
            set = a();
            v5.C();
            if (!set.isEmpty()) {
                C2107i c2107i = (C2107i) this.f6965l;
                synchronized (c2107i.f23934i) {
                    Iterator it = c2107i.f23934i.iterator();
                    while (true) {
                        C1975b c1975b = (C1975b) it;
                        if (c1975b.hasNext()) {
                            ((AbstractC2106h) ((Map.Entry) c1975b.next()).getValue()).a(set);
                        }
                    }
                }
            }
        } finally {
            v5.j();
        }
    }

    public x4.i a() {
        C2107i c2107i = (C2107i) this.f6965l;
        x4.i iVar = new x4.i();
        Cursor l2 = c2107i.f23928a.l(new E1.g("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        while (l2.moveToNext()) {
            try {
                iVar.add(Integer.valueOf(l2.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    e2.e.f(l2, th);
                    throw th2;
                }
            }
        }
        l2.close();
        x4.i c6 = com.bumptech.glide.d.c(iVar);
        if (!c6.f25076k.isEmpty()) {
            if (((C2107i) this.f6965l).g != null) {
                C2230j c2230j = ((C2107i) this.f6965l).g;
                if (c2230j != null) {
                    c2230j.c();
                    return c6;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        }
        return c6;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        com.luutinhit.launcher6.leftpage.widgets.M m5;
        Bitmap bitmap;
        long j6;
        C1922k c1922k;
        int i6;
        int i7;
        e0 e0Var;
        int height;
        long j7 = 0;
        int i8 = 0;
        switch (this.f6964k) {
            case 0:
                ((H) this.f6965l).x();
                return;
            case 1:
                FavoriteContactWidget.I0((FavoriteContactWidget) this.f6965l);
                return;
            case 2:
                MusicWidget musicWidget = (MusicWidget) this.f6965l;
                musicWidget.f18719r1 = false;
                if (musicWidget.isAttachedToWindow() && musicWidget.getWindowVisibility() == 0 && musicWidget.isShown() && (m5 = musicWidget.f18720s1) != null && m5.f18664f && m5.f18665h > 0) {
                    musicWidget.N0(m5);
                    Handler handler = musicWidget.f18708d1;
                    if (handler != null) {
                        musicWidget.f18719r1 = true;
                        handler.postDelayed(this, 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i9 = AnimationsActivity.f19667Y;
                AnimationsActivity animationsActivity = (AnimationsActivity) this.f6965l;
                animationsActivity.getClass();
                try {
                    try {
                        animationsActivity.startActivity(new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER").putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", new ComponentName(animationsActivity, (Class<?>) LiveWallpaperService.class)).addFlags(268435456));
                        animationsActivity.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    } catch (ActivityNotFoundException unused) {
                        animationsActivity.startActivity(new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER").addFlags(268435456));
                        animationsActivity.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    }
                } catch (Throwable unused2) {
                    Toast.makeText(animationsActivity, R.string.toast_failed_launch_wallpaper_chooser, 1).show();
                    return;
                }
            case 4:
                break;
            case 5:
                LiveWallpaperRenderer.a((LiveWallpaperRenderer) this.f6965l);
                return;
            case 6:
                g2.e eVar = (g2.e) this.f6965l;
                long j8 = g2.e.L((Context) eVar.f21497l).getLong("app_set_id_last_used_time", -1L);
                if (j8 != -1) {
                    j6 = j8 + 33696000000L;
                } else {
                    j6 = -1;
                }
                if (j6 != -1 && System.currentTimeMillis() > j6) {
                    Context context = (Context) eVar.f21497l;
                    if (!g2.e.L(context).edit().remove("app_set_id").commit()) {
                        String valueOf = String.valueOf(context.getPackageName());
                        if (valueOf.length() != 0) {
                            "Failed to clear app set ID generated for App ".concat(valueOf);
                        }
                    }
                    if (!context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                        String valueOf2 = String.valueOf(context.getPackageName());
                        if (valueOf2.length() != 0) {
                            "Failed to clear app set ID last used time for App ".concat(valueOf2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                C1778e c1778e = (C1778e) this.f6965l;
                c1778e.a(true);
                c1778e.invalidateSelf();
                return;
            case 8:
                C1909d0 c1909d0 = (C1909d0) this.f6965l;
                c1909d0.f22506w = null;
                c1909d0.drawableStateChanged();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) this.f6965l).f5272k;
                if (actionMenuView != null && (c1922k = actionMenuView.f5106D) != null) {
                    c1922k.n();
                    return;
                }
                return;
            case 10:
                n3.j jVar = (n3.j) this.f6965l;
                if (jVar.f23161P0 && jVar.isAttachedToWindow() && jVar.f23180Z1 != null && jVar.B()) {
                    if (!jVar.w1) {
                        jVar.f23180Z1.d(50L);
                    }
                    jVar.postDelayed(this, 50L);
                    return;
                }
                return;
            case 11:
                C2074i c2074i = (C2074i) this.f6965l;
                int i10 = c2074i.f23736K;
                ValueAnimator valueAnimator = c2074i.f23735J;
                if (i10 != 1) {
                    if (i10 != 2) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                c2074i.f23736K = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 12:
                C2084s c2084s = (C2084s) this.f6965l;
                if (c2084s.f23828m != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j9 = c2084s.f23825L;
                    if (j9 != Long.MIN_VALUE) {
                        j7 = currentTimeMillis - j9;
                    }
                    long j10 = j7;
                    AbstractC2057L layoutManager = c2084s.f23815B.getLayoutManager();
                    if (c2084s.f23824K == null) {
                        c2084s.f23824K = new Rect();
                    }
                    View view = c2084s.f23828m.f23681k;
                    Rect rect = c2084s.f23824K;
                    RecyclerView recyclerView = layoutManager.f23599b;
                    if (recyclerView == null) {
                        rect.set(0, 0, 0, 0);
                    } else {
                        rect.set(recyclerView.U(view));
                    }
                    if (layoutManager.d()) {
                        int i11 = (int) (c2084s.f23835t + c2084s.f23833r);
                        int paddingLeft = (i11 - c2084s.f23824K.left) - c2084s.f23815B.getPaddingLeft();
                        float f6 = c2084s.f23833r;
                        if ((f6 < 0.0f && paddingLeft < 0) || (f6 > 0.0f && (paddingLeft = ((c2084s.f23828m.f23681k.getWidth() + i11) + c2084s.f23824K.right) - (c2084s.f23815B.getWidth() - c2084s.f23815B.getPaddingRight())) > 0)) {
                            i6 = paddingLeft;
                            if (layoutManager.e()) {
                                int i12 = (int) (c2084s.f23836u + c2084s.f23834s);
                                int paddingTop = (i12 - c2084s.f23824K.top) - c2084s.f23815B.getPaddingTop();
                                float f7 = c2084s.f23834s;
                                if (f7 < 0.0f && paddingTop < 0) {
                                    i8 = paddingTop;
                                } else if (f7 > 0.0f && (height = ((c2084s.f23828m.f23681k.getHeight() + i12) + c2084s.f23824K.bottom) - (c2084s.f23815B.getHeight() - c2084s.f23815B.getPaddingBottom())) > 0) {
                                    i8 = height;
                                }
                            }
                            if (i6 != 0) {
                                RecyclerView recyclerView2 = c2084s.f23815B;
                                int width = c2084s.f23828m.f23681k.getWidth();
                                c2084s.f23815B.getWidth();
                                i6 = c2084s.f23838w.h(recyclerView2, width, i6, j10);
                            }
                            i7 = i6;
                            if (i8 == 0) {
                                RecyclerView recyclerView3 = c2084s.f23815B;
                                int height2 = c2084s.f23828m.f23681k.getHeight();
                                c2084s.f23815B.getHeight();
                                i8 = c2084s.f23838w.h(recyclerView3, height2, i8, j10);
                            }
                            if (i7 != 0 && i8 == 0) {
                                c2084s.f23825L = Long.MIN_VALUE;
                                return;
                            }
                            if (c2084s.f23825L == Long.MIN_VALUE) {
                                c2084s.f23825L = currentTimeMillis;
                            }
                            c2084s.f23815B.scrollBy(i7, i8);
                            e0Var = c2084s.f23828m;
                            if (e0Var != null) {
                                c2084s.q(e0Var);
                            }
                            c2084s.f23815B.removeCallbacks(c2084s.f23816C);
                            RecyclerView recyclerView4 = c2084s.f23815B;
                            WeakHashMap weakHashMap = S.f2213a;
                            recyclerView4.postOnAnimation(this);
                            return;
                        }
                    }
                    i6 = 0;
                    if (layoutManager.e()) {
                    }
                    if (i6 != 0) {
                    }
                    i7 = i6;
                    if (i8 == 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (c2084s.f23825L == Long.MIN_VALUE) {
                    }
                    c2084s.f23815B.scrollBy(i7, i8);
                    e0Var = c2084s.f23828m;
                    if (e0Var != null) {
                    }
                    c2084s.f23815B.removeCallbacks(c2084s.f23816C);
                    RecyclerView recyclerView42 = c2084s.f23815B;
                    WeakHashMap weakHashMap2 = S.f2213a;
                    recyclerView42.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                ((StaggeredGridLayoutManager) this.f6965l).D0();
                return;
            case 14:
                b();
                return;
            case 15:
                c();
                return;
            case 16:
                ((MemoryDumpActivity) this.f6965l).finish();
                return;
            case 17:
                C2194p c2194p = (C2194p) this.f6965l;
                if (c2194p.f24876Q) {
                    c2194p.invalidateSelf();
                    c2194p.scheduleSelf(this, (1000 - (System.currentTimeMillis() % 1000)) + SystemClock.uptimeMillis());
                    return;
                }
                return;
            case 18:
                CustomIconView customIconView = (CustomIconView) this.f6965l;
                if (customIconView.f19216A && customIconView.f19220p && customIconView.isShown()) {
                    customIconView.invalidate();
                    customIconView.postDelayed(this, 1000L);
                    return;
                }
                return;
            default:
                V1.l lVar = (V1.l) this.f6965l;
                lVar.f3710b = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) lVar.f3709a;
                V.e eVar2 = bottomSheetBehavior.f16066K;
                if (eVar2 != null && eVar2.g()) {
                    lVar.d(lVar.f3711c);
                    return;
                } else {
                    if (bottomSheetBehavior.f16065J == 2) {
                        bottomSheetBehavior.B(lVar.f3711c);
                        return;
                    }
                    return;
                }
        }
        while (!((LiquidGlassConfigActivity) this.f6965l).f19857f1) {
            ((LiquidGlassConfigActivity) this.f6965l).f19854d1.set(false);
            int i13 = ((LiquidGlassConfigActivity) this.f6965l).f19856e1;
            Bitmap bitmap2 = ((LiquidGlassConfigActivity) this.f6965l).f19844Y0;
            LiquidGlassConfigActivity liquidGlassConfigActivity = (LiquidGlassConfigActivity) this.f6965l;
            int i14 = liquidGlassConfigActivity.f19838V0;
            int i15 = liquidGlassConfigActivity.f19840W0;
            if (i13 >= 0 && bitmap2 != null && i14 > 0 && i15 > 0) {
                if (i13 != liquidGlassConfigActivity.h1 || liquidGlassConfigActivity.f19862i1 != bitmap2) {
                    int i16 = (i13 >> 8) & 255;
                    int i17 = i13 & 255;
                    synchronized (liquidGlassConfigActivity.f19842X0) {
                        try {
                            if (!liquidGlassConfigActivity.f19857f1 && !bitmap2.isRecycled()) {
                                if (i17 <= 0 && bitmap2.getWidth() == i14 && bitmap2.getHeight() == i15) {
                                    bitmap = bitmap2;
                                } else {
                                    float f8 = i16;
                                    int min = Math.min(2048, Math.max(1, Math.round(i14 / f8)));
                                    int min2 = Math.min(2048, Math.max(1, Math.round(i15 / f8)));
                                    if (bitmap2.getWidth() == min && bitmap2.getHeight() == min2) {
                                        bitmap = bitmap2;
                                    } else {
                                        Bitmap bitmap3 = liquidGlassConfigActivity.j1;
                                        if (bitmap3 != null) {
                                            if (!bitmap3.isRecycled()) {
                                                if (liquidGlassConfigActivity.j1.getWidth() == min) {
                                                    if (liquidGlassConfigActivity.j1.getHeight() != min2) {
                                                    }
                                                    liquidGlassConfigActivity.m1.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                                                    liquidGlassConfigActivity.f19870n1.set(0, 0, min, min2);
                                                    liquidGlassConfigActivity.f19865k1.drawBitmap(bitmap2, liquidGlassConfigActivity.m1, liquidGlassConfigActivity.f19870n1, liquidGlassConfigActivity.f19867l1);
                                                    bitmap = liquidGlassConfigActivity.j1;
                                                }
                                            }
                                        }
                                        Bitmap bitmap4 = liquidGlassConfigActivity.j1;
                                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                                            liquidGlassConfigActivity.j1.recycle();
                                        }
                                        Bitmap createBitmap = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                                        liquidGlassConfigActivity.j1 = createBitmap;
                                        liquidGlassConfigActivity.f19865k1.setBitmap(createBitmap);
                                        liquidGlassConfigActivity.m1.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                                        liquidGlassConfigActivity.f19870n1.set(0, 0, min, min2);
                                        liquidGlassConfigActivity.f19865k1.drawBitmap(bitmap2, liquidGlassConfigActivity.m1, liquidGlassConfigActivity.f19870n1, liquidGlassConfigActivity.f19867l1);
                                        bitmap = liquidGlassConfigActivity.j1;
                                    }
                                    if (i17 > 0) {
                                        bitmap = Toolkit.INSTANCE.blur(bitmap, Math.min(i17, 25));
                                    }
                                }
                            }
                        } catch (OutOfMemoryError e) {
                            e.getMessage();
                        } catch (Throwable th) {
                            th.getMessage();
                        } finally {
                        }
                        bitmap = null;
                    }
                    LiquidGlassConfigActivity liquidGlassConfigActivity2 = (LiquidGlassConfigActivity) this.f6965l;
                    liquidGlassConfigActivity2.h1 = i13;
                    liquidGlassConfigActivity2.f19862i1 = bitmap2;
                    if (bitmap != null && !liquidGlassConfigActivity2.f19857f1) {
                        ((LiquidGlassConfigActivity) this.f6965l).f19852c1.post(new D3.i(this, bitmap2, i13, bitmap));
                    }
                }
                if (((LiquidGlassConfigActivity) this.f6965l).f19856e1 == i13) {
                    return;
                }
            } else if (liquidGlassConfigActivity.f19856e1 == i13) {
                return;
            }
        }
    }
}
