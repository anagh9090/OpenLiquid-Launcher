package B3;

import I2.G;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.location.LocationManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.B;
import androidx.lifecycle.EnumC0209l;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Range2d;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.appslibrary.AppsLibraryBubbleTextView;
import com.luutinhit.launcher6.appslibrary.AppsLibraryItemFull;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import com.luutinhit.launcherios.themestudio.ui.FlexiblePhoneMockupView;
import com.luutinhit.weather.WeatherActivity;
import d1.C1708b;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import l3.C1893f;
import m3.C1956d;
import m3.C1963k;
import m3.InterfaceC1961i;
import p3.C2011f;
import p3.C2012g;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import w3.M;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f574k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f575l;

    public /* synthetic */ l(int i6, Object obj) {
        this.f574k = i6;
        this.f575l = obj;
    }

    private final void a() {
        androidx.emoji2.text.n nVar = (androidx.emoji2.text.n) this.f575l;
        synchronized (nVar.f5984n) {
            try {
                if (nVar.f5988r == null) {
                    return;
                }
                try {
                    L.i d6 = nVar.d();
                    int i6 = d6.e;
                    if (i6 == 2) {
                        synchronized (nVar.f5984n) {
                        }
                    }
                    if (i6 == 0) {
                        try {
                            int i7 = K.i.f1809a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            T1.j jVar = nVar.f5983m;
                            Context context = nVar.f5981k;
                            jVar.getClass();
                            L.i[] iVarArr = {d6};
                            com.bumptech.glide.e eVar = H.e.f1418a;
                            android.support.v4.media.session.i.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface u4 = H.e.f1418a.u(context, iVarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer D5 = e2.e.D(nVar.f5981k, d6.f2035a);
                                if (D5 != null && u4 != null) {
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        C1956d c1956d = new C1956d(u4, e5.b.F(D5));
                                        Trace.endSection();
                                        synchronized (nVar.f5984n) {
                                            try {
                                                e2.e eVar2 = nVar.f5988r;
                                                if (eVar2 != null) {
                                                    eVar2.G(c1956d);
                                                }
                                            } finally {
                                            }
                                        }
                                        nVar.a();
                                        return;
                                    } finally {
                                        int i8 = K.i.f1809a;
                                    }
                                }
                                throw new RuntimeException("Unable to open file.");
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                } catch (Throwable th2) {
                    synchronized (nVar.f5984n) {
                        try {
                            e2.e eVar3 = nVar.f5988r;
                            if (eVar3 != null) {
                                eVar3.F(th2);
                            }
                            nVar.a();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    private final void b() {
        com.luutinhit.weather.network.j jVar = (com.luutinhit.weather.network.j) this.f575l;
        synchronized (jVar.f20932k) {
            com.luutinhit.launcherios.activity.u uVar = jVar.f20925b;
            jVar.f20925b = null;
            if (uVar != null) {
                try {
                    ((r2.l) ((C1708b) uVar.f20090l).f21053l).j(null);
                } catch (Throwable unused) {
                }
            }
            LocationManager locationManager = jVar.f20924a;
            if (locationManager != null) {
                try {
                    locationManager.removeUpdates(jVar.f20933l);
                } catch (Throwable unused2) {
                }
                try {
                    locationManager.removeUpdates(jVar.f20934m);
                } catch (Throwable unused3) {
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:62|(2:68|(19:71|(3:100|(1:102)|103)|75|76|77|78|79|80|81|82|83|84|85|86|(1:88)(1:95)|89|(1:91)(1:94)|92|93))|104|76|77|78|79|80|81|82|83|84|85|86|(0)(0)|89|(0)(0)|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020c, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        int width;
        RecyclerView recyclerView;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList;
        int i10;
        int i11;
        Bitmap bitmap;
        Canvas canvas;
        final int i12;
        int i13;
        int[] iArr;
        int i14;
        Bitmap bitmap2;
        final int i15;
        boolean z6 = false;
        switch (this.f574k) {
            case 0:
                int i16 = WidgetsContainerView.f19404u0;
                SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = (SlidingUpWidgetsCellAppStyle) this.f575l;
                slidingUpWidgetsCellAppStyle.requestFocus();
                slidingUpWidgetsCellAppStyle.setVisibility(0);
                slidingUpWidgetsCellAppStyle.setPanelState(A3.e.f99k);
                return;
            case 1:
                ((Q3.e) this.f575l).f();
                return;
            case 2:
                int i17 = FlexiblePhoneMockupView.f20524d0;
                FlexiblePhoneMockupView flexiblePhoneMockupView = (FlexiblePhoneMockupView) this.f575l;
                flexiblePhoneMockupView.d();
                flexiblePhoneMockupView.e();
                return;
            case 3:
                W4.f fVar = (W4.f) this.f575l;
                fVar.getClass();
                while (true) {
                    long a6 = fVar.a(System.nanoTime());
                    if (a6 == -1) {
                        return;
                    }
                    if (a6 > 0) {
                        long j6 = a6 / 1000000;
                        long j7 = a6 - (1000000 * j6);
                        synchronized (fVar) {
                            try {
                                fVar.wait(j6, (int) j7);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            case 4:
                ((ComponentActivity) this.f575l).invalidateOptionsMenu();
                return;
            case 5:
                a();
                return;
            case 6:
                B b2 = (B) this.f575l;
                I4.d.e(b2, "this$0");
                int i18 = b2.f6238l;
                androidx.lifecycle.t tVar = b2.f6242p;
                if (i18 == 0) {
                    z5 = true;
                    b2.f6239m = true;
                    tVar.d(EnumC0209l.ON_PAUSE);
                } else {
                    z5 = true;
                }
                if (b2.f6237k == 0 && b2.f6239m) {
                    tVar.d(EnumC0209l.ON_STOP);
                    b2.f6240n = z5;
                    return;
                }
                return;
            case 7:
                com.luutinhit.launcher6.appslibrary.e eVar = (com.luutinhit.launcher6.appslibrary.e) this.f575l;
                eVar.f17701w = false;
                if (!eVar.f17702x) {
                    RecyclerView recyclerView2 = (RecyclerView) eVar.f17684d.get();
                    ArrayList arrayList2 = eVar.f17685f;
                    if (recyclerView2 != null && arrayList2 != null && !arrayList2.isEmpty() && (width = recyclerView2.getWidth()) > 0) {
                        int i19 = eVar.f17699u + 1;
                        eVar.f17699u = i19;
                        int i20 = M.f24670x;
                        boolean z7 = eVar.f17690l;
                        boolean z8 = eVar.f17691m;
                        int paddingLeft = recyclerView2.getPaddingLeft();
                        int paddingRight = recyclerView2.getPaddingRight();
                        int paddingTop = recyclerView2.getPaddingTop();
                        int paddingBottom = recyclerView2.getPaddingBottom();
                        int max = Math.max(2, (width - paddingLeft) - paddingRight);
                        int i21 = eVar.g;
                        int max2 = Math.max(2, (max - i21) / 2);
                        boolean z9 = f3.z(recyclerView2.getResources());
                        int i22 = eVar.f17689k;
                        int i23 = eVar.f17686h;
                        int i24 = 0;
                        while (true) {
                            if (i24 < recyclerView2.getChildCount()) {
                                View childAt = recyclerView2.getChildAt(i24);
                                recyclerView = recyclerView2;
                                if (childAt instanceof AppsLibraryItemFull) {
                                    AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) childAt;
                                    if (childAt.getHeight() > max2) {
                                        i22 = Math.max(1, (childAt.getHeight() - max2) - eVar.f17687i);
                                        AppsLibraryBubbleTextView appsLibraryBubbleTextView = (AppsLibraryBubbleTextView) appsLibraryItemFull.findViewById(R.id.app_1);
                                        if (appsLibraryBubbleTextView != null && appsLibraryBubbleTextView.getIconSize() > 0) {
                                            i23 = appsLibraryBubbleTextView.getIconSize();
                                        }
                                    }
                                }
                                i24++;
                                recyclerView2 = recyclerView;
                            } else {
                                recyclerView = recyclerView2;
                            }
                        }
                        int i25 = i22 + eVar.f17687i + max2;
                        int min = Math.min(arrayList2.size(), 14);
                        int i26 = i21 / 2;
                        float f6 = max * 0.5f;
                        int u4 = M.u();
                        if (M.L()) {
                            i6 = M.G(M.f24667u);
                        } else {
                            i6 = 0;
                        }
                        ArrayList arrayList3 = new ArrayList(min);
                        int i27 = paddingTop;
                        int i28 = 0;
                        while (i28 < min) {
                            ArrayList arrayList4 = arrayList2;
                            j3.b bVar = (j3.b) arrayList2.get(i28);
                            int i29 = i28 % 2;
                            int i30 = i28 / 2;
                            if (z9) {
                                i7 = min;
                                i8 = 1 - i29;
                            } else {
                                i7 = min;
                                i8 = i29;
                            }
                            if (z9) {
                                i9 = i21 - (((i29 + 1) * i21) / 2);
                            } else {
                                i9 = (i29 * i21) / 2;
                            }
                            int i31 = i28;
                            int i32 = i9;
                            int i33 = paddingTop;
                            float f7 = (i8 * f6) + paddingLeft + i32;
                            float f8 = ((i25 + i26) * i30) + i33;
                            i27 = Math.max(i27, Math.round(i25 + f8));
                            int i34 = i25;
                            String str = bVar.f21892a;
                            if (str == null) {
                                str = "";
                            }
                            int i35 = paddingLeft;
                            boolean z10 = bVar.f21894c;
                            com.luutinhit.launcher6.appslibrary.c cVar = new com.luutinhit.launcher6.appslibrary.c(f7, f8, str, z10);
                            if (!z10 && (arrayList = bVar.f21893b) != null && !arrayList.isEmpty()) {
                                int size = bVar.f21893b.size();
                                if (size > 4) {
                                    for (int i36 = 0; i36 < 3; i36++) {
                                        cVar.e[i36] = com.luutinhit.launcher6.appslibrary.e.e((C1558c) bVar.f21893b.get(i36), u4, z7, i6);
                                    }
                                    int i37 = 0;
                                    for (int min2 = Math.min(size - 3, 4); i37 < min2; min2 = min2) {
                                        cVar.f17663f[i37] = com.luutinhit.launcher6.appslibrary.e.e((C1558c) bVar.f21893b.get(i37 + 3), u4, z7, i6);
                                        i37++;
                                    }
                                    cVar.g = true;
                                } else {
                                    for (int i38 = 0; i38 < Math.min(size, 4); i38++) {
                                        cVar.e[i38] = com.luutinhit.launcher6.appslibrary.e.e((C1558c) bVar.f21893b.get(i38), u4, z7, i6);
                                    }
                                }
                            }
                            arrayList3.add(cVar);
                            i28 = i31 + 1;
                            paddingTop = i33;
                            arrayList2 = arrayList4;
                            i25 = i34;
                            min = i7;
                            paddingLeft = i35;
                        }
                        int max3 = Math.max(recyclerView.getHeight(), i27 + paddingBottom);
                        com.luutinhit.launcher6.appslibrary.d dVar = new com.luutinhit.launcher6.appslibrary.d(i19, i20, width, max3, max2, i23, eVar.f17687i, eVar.f17688j, z7, z8, eVar.f17678C, arrayList3);
                        if (max3 > 0 && !arrayList3.isEmpty()) {
                            int min3 = Math.min(arrayList3.size(), 14);
                            eVar.f17693o = min3;
                            for (int i39 = 0; i39 < min3; i39++) {
                                eVar.f17692n[i39] = ((com.luutinhit.launcher6.appslibrary.c) dVar.f17673l.get(i39)).f17660b;
                            }
                            com.luutinhit.launcher6.appslibrary.e.f17675G.execute(new t(6, eVar, dVar));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((com.luutinhit.launcher6.appslibrary.h) this.f575l).e(false);
                return;
            case 9:
                ((com.luutinhit.launcher6.appslibrary.n) this.f575l).c0();
                return;
            case 10:
                ((AnalogClockWidget_2x2) this.f575l).M0();
                return;
            case 11:
                CalendarWidget.I0((CalendarWidget) this.f575l);
                return;
            case 12:
                int i40 = CountdownWidget.f18596r1;
                ((CountdownWidget) this.f575l).J0();
                return;
            case 13:
                ((DigitalClockWidget_2x2) this.f575l).M0();
                return;
            case 14:
                int[] iArr2 = NotesWidget.f18737r1;
                ((NotesWidget) this.f575l).K0();
                return;
            case 15:
                ((P3.d) this.f575l).e();
                return;
            case 16:
                int i41 = WeatherActivity.f20788g0;
                WeatherActivity weatherActivity = (WeatherActivity) this.f575l;
                if (!weatherActivity.isFinishing() && !weatherActivity.isDestroyed()) {
                    weatherActivity.U(true);
                    return;
                }
                return;
            case 17:
                ((ValueAnimator) this.f575l).start();
                return;
            case 18:
                b();
                return;
            case 19:
                ((com.luutinhit.weather.network.o) this.f575l).f(null, null, new IllegalStateException("ConnectionFailed"));
                return;
            case 20:
                Toast.makeText(((C1893f) this.f575l).f22311a, R.string.need_some_permission_to_make_blur_effect, 0).show();
                return;
            case C0898l7.zzm /* 21 */:
                ((Toolbar) this.f575l).m();
                return;
            case 22:
                final C1963k c1963k = (C1963k) this.f575l;
                c1963k.f22865B = false;
                if (!c1963k.f22866C) {
                    if (c1963k.f22898z) {
                        c1963k.f22864A = true;
                        return;
                    }
                    LiquidGlassView liquidGlassView = (LiquidGlassView) c1963k.f22875a.get();
                    View view = (View) c1963k.f22876b.get();
                    if (liquidGlassView != null && view != null && liquidGlassView.isAttachedToWindow()) {
                        int width2 = view.getWidth();
                        int height = view.getHeight();
                        if (width2 > 0 && height > 0 && width2 > 0 && height > 0) {
                            int max4 = Math.max(1, width2 / c1963k.f22869F);
                            int max5 = Math.max(1, height / c1963k.f22869F);
                            Bitmap bitmap3 = c1963k.f22886n;
                            if (bitmap3 == null || c1963k.f22890r != max4 || c1963k.f22891s != max5 || bitmap3.isRecycled()) {
                                c1963k.b();
                                try {
                                    c1963k.f22890r = max4;
                                    c1963k.f22891s = max5;
                                    c1963k.f22892t = width2;
                                    c1963k.f22893u = height;
                                    c1963k.f22894v = null;
                                    c1963k.f22895w = -1;
                                    c1963k.f22896x = -1;
                                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                    c1963k.f22886n = Bitmap.createBitmap(max4, max5, config);
                                    c1963k.f22887o = new Canvas(c1963k.f22886n);
                                    c1963k.f22888p = Bitmap.createBitmap(max4, max5, config);
                                    c1963k.f22889q = new Canvas(c1963k.f22888p);
                                    c1963k.f22882j = Bitmap.createBitmap(max4, max5, config);
                                    c1963k.f22883k = new Canvas(c1963k.f22882j);
                                    c1963k.f22884l = Bitmap.createBitmap(max4, max5, config);
                                    c1963k.f22885m = new Canvas(c1963k.f22884l);
                                    c1963k.f22897y = 0;
                                } catch (Throwable unused2) {
                                    c1963k.b();
                                    return;
                                }
                            }
                            int height2 = liquidGlassView.getHeight();
                            if (!c1963k.f22867D && height2 > 0 && height2 < height) {
                                int[] iArr3 = c1963k.e;
                                liquidGlassView.getLocationOnScreen(iArr3);
                                int[] iArr4 = c1963k.f22879f;
                                view.getLocationOnScreen(iArr4);
                                int i42 = iArr3[1] - iArr4[1];
                                i11 = Math.max(0, height - height2);
                                if (i42 >= height) {
                                    i10 = height;
                                } else {
                                    i11 = Math.max(0, Math.min(i42, i11));
                                    i10 = Math.min(height, Math.max(i42 + height2, height));
                                }
                            } else {
                                i10 = height;
                                i11 = 0;
                            }
                            float f9 = c1963k.f22890r / width2;
                            float f10 = c1963k.f22891s / height;
                            int i43 = c1963k.f22868E;
                            int max6 = Math.max(0, (int) Math.floor(i11 * f10));
                            int min4 = Math.min(c1963k.f22891s, (int) Math.ceil(i10 * f10));
                            final int max7 = Math.max(0, max6 - (i43 * 2));
                            final int min5 = Math.min(c1963k.f22891s, min4 + i43);
                            final int max8 = Math.max(0, max7 - i43);
                            final int min6 = Math.min(c1963k.f22891s, i43 + min5);
                            if (min6 > max8 && min5 > max7) {
                                c1963k.f22898z = true;
                                c1963k.f22864A = false;
                                c1963k.f22873J = 0L;
                                c1963k.f22872I = SystemClock.uptimeMillis();
                                int[] iArr5 = c1963k.f22878d;
                                View[] viewArr = c1963k.f22877c;
                                if (viewArr != 0 && iArr5 != null) {
                                    int i44 = 0;
                                    while (i44 < viewArr.length) {
                                        G g = viewArr[i44];
                                        if (g instanceof InterfaceC1961i) {
                                            i13 = 1;
                                            ((InterfaceC1961i) g).setSuppressDrawForCapture(true);
                                        } else {
                                            i13 = 1;
                                            if (g != 0) {
                                                iArr5[i44] = g.getVisibility();
                                                g.setVisibility(4);
                                            }
                                        }
                                        i44 += i13;
                                    }
                                }
                                try {
                                    c1963k.f22887o.save();
                                    c1963k.f22887o.clipRect(0, max8, c1963k.f22890r, min6);
                                    c1963k.f22887o.drawColor(0, PorterDuff.Mode.CLEAR);
                                    c1963k.f22887o.scale(f9, f10);
                                    view.draw(c1963k.f22887o);
                                    c1963k.f22887o.restore();
                                    if (viewArr != 0 && iArr5 != null) {
                                        for (int i45 = 0; i45 < viewArr.length; i45++) {
                                            G g5 = viewArr[i45];
                                            if (g5 instanceof InterfaceC1961i) {
                                                ((InterfaceC1961i) g5).setSuppressDrawForCapture(false);
                                            } else if (g5 != 0) {
                                                g5.setVisibility(iArr5[i45]);
                                            }
                                        }
                                    }
                                } catch (Throwable unused3) {
                                    if (viewArr != 0 && iArr5 != null) {
                                        for (int i46 = 0; i46 < viewArr.length; i46++) {
                                            G g6 = viewArr[i46];
                                            if (g6 instanceof InterfaceC1961i) {
                                                ((InterfaceC1961i) g6).setSuppressDrawForCapture(false);
                                            } else if (g6 != 0) {
                                                g6.setVisibility(iArr5[i46]);
                                            }
                                        }
                                    }
                                }
                                int i47 = c1963k.f22897y;
                                if (i47 == 0) {
                                    bitmap = c1963k.f22884l;
                                } else {
                                    bitmap = c1963k.f22882j;
                                }
                                final Bitmap bitmap4 = bitmap;
                                if (i47 == 0) {
                                    canvas = c1963k.f22885m;
                                } else {
                                    canvas = c1963k.f22883k;
                                }
                                final Canvas canvas2 = canvas;
                                if (i47 == 0) {
                                    i12 = 1;
                                } else {
                                    i12 = 0;
                                }
                                final Bitmap bitmap5 = c1963k.f22881i;
                                final int i48 = c1963k.f22868E;
                                m3.l.f22899a.execute(new Runnable() { // from class: m3.j
                                    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2  */
                                    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3 A[Catch: all -> 0x00e0, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:5:0x001b, B:10:0x0024, B:16:0x0096, B:20:0x00cf, B:22:0x00d3, B:60:0x00ac, B:66:0x00c6, B:67:0x00b8, B:70:0x00c0, B:12:0x007d, B:15:0x0091), top: B:4:0x001b }] */
                                    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
                                    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:38:0x00f4, B:43:0x00fb, B:47:0x0112, B:49:0x0117, B:51:0x011d, B:52:0x010c), top: B:35:0x00f0 }] */
                                    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac A[Catch: all -> 0x00e0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:5:0x001b, B:10:0x0024, B:16:0x0096, B:20:0x00cf, B:22:0x00d3, B:60:0x00ac, B:66:0x00c6, B:67:0x00b8, B:70:0x00c0, B:12:0x007d, B:15:0x0091), top: B:4:0x001b }] */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void run() {
                                        boolean z11;
                                        C1963k c1963k2 = C1963k.this;
                                        int i49 = max8;
                                        int i50 = min6;
                                        Bitmap bitmap6 = bitmap5;
                                        int i51 = i48;
                                        Canvas canvas3 = canvas2;
                                        int i52 = max7;
                                        int i53 = min5;
                                        Bitmap bitmap7 = bitmap4;
                                        int i54 = i12;
                                        c1963k2.getClass();
                                        boolean z12 = false;
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable unused4) {
                                            z12 = false;
                                            try {
                                                if (i51 > 0) {
                                                }
                                                z11 = true;
                                            } catch (Throwable unused5) {
                                            }
                                            l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                            return;
                                        }
                                        synchronized (c1963k2) {
                                            try {
                                                if (c1963k2.f22866C) {
                                                    return;
                                                }
                                                c1963k2.f22880h.set(0, i49, c1963k2.f22890r, i50);
                                                try {
                                                    if (bitmap6 != null) {
                                                        try {
                                                            if (!bitmap6.isRecycled()) {
                                                                int width3 = bitmap6.getWidth();
                                                                int height3 = bitmap6.getHeight();
                                                                float f11 = height3;
                                                                int max9 = Math.max(0, (int) Math.floor((i49 * f11) / c1963k2.f22891s));
                                                                c1963k2.g.set(0, max9, width3, Math.max(max9 + 1, Math.min(height3, (int) Math.ceil((i50 * f11) / c1963k2.f22891s))));
                                                                c1963k2.f22889q.drawBitmap(bitmap6, c1963k2.g, c1963k2.f22880h, (Paint) null);
                                                                Canvas canvas4 = c1963k2.f22889q;
                                                                Bitmap bitmap8 = c1963k2.f22886n;
                                                                Rect rect = c1963k2.f22880h;
                                                                canvas4.drawBitmap(bitmap8, rect, rect, (Paint) null);
                                                                if (i51 > 0) {
                                                                    if (canvas3 != null) {
                                                                        Bitmap bitmap9 = c1963k2.f22888p;
                                                                        Rect rect2 = c1963k2.f22880h;
                                                                        canvas3.drawBitmap(bitmap9, rect2, rect2, (Paint) null);
                                                                    }
                                                                } else {
                                                                    if (c1963k2.f22894v == null || c1963k2.f22895w != i52 || c1963k2.f22896x != i53) {
                                                                        c1963k2.f22894v = new Range2d(0, c1963k2.f22890r, i52, i53);
                                                                        c1963k2.f22895w = i52;
                                                                        c1963k2.f22896x = i53;
                                                                    }
                                                                    Toolkit.INSTANCE.blurInto(c1963k2.f22888p, bitmap7, i51, c1963k2.f22894v);
                                                                }
                                                                if (c1963k2.f22890r > 0) {
                                                                    if (c1963k2.f22891s > 0) {
                                                                        bitmap7.setPixel(0, 0, bitmap7.getPixel(0, 0));
                                                                    }
                                                                }
                                                                z11 = true;
                                                                l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                                                return;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            z12 = false;
                                                            try {
                                                                throw th;
                                                            } catch (Throwable unused6) {
                                                                if (i51 > 0) {
                                                                    if (canvas3 != null) {
                                                                        canvas3.drawBitmap(c1963k2.f22888p, 0.0f, 0.0f, (Paint) null);
                                                                    }
                                                                    z11 = z12;
                                                                    l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                                                    return;
                                                                }
                                                                Bitmap O5 = com.bumptech.glide.d.O(c1963k2.f22888p, c1963k2.f22890r, c1963k2.f22891s, i51);
                                                                if (O5 != null) {
                                                                    if (canvas3 == null) {
                                                                        canvas3 = new Canvas(bitmap7);
                                                                    }
                                                                    canvas3.drawBitmap(O5, 0.0f, 0.0f, (Paint) null);
                                                                    if (O5 != bitmap7 && !O5.isRecycled()) {
                                                                        O5.recycle();
                                                                    }
                                                                }
                                                                z11 = z12;
                                                                l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                                                return;
                                                                z11 = true;
                                                                l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    z11 = true;
                                                    l.f22900b.post(new com.luutinhit.launcher6.ioslauncher.b(c1963k2, z11, i54, bitmap7));
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z12 = true;
                                                    throw th;
                                                }
                                                c1963k2.f22889q.save();
                                                c1963k2.f22889q.clipRect(c1963k2.f22880h);
                                                c1963k2.f22889q.drawColor(0, PorterDuff.Mode.CLEAR);
                                                c1963k2.f22889q.restore();
                                                Canvas canvas42 = c1963k2.f22889q;
                                                Bitmap bitmap82 = c1963k2.f22886n;
                                                Rect rect3 = c1963k2.f22880h;
                                                canvas42.drawBitmap(bitmap82, rect3, rect3, (Paint) null);
                                                if (i51 > 0) {
                                                }
                                                if (c1963k2.f22890r > 0) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((LiquidGlassView) this.f575l).b0();
                return;
            case 24:
                final m3.t tVar2 = (m3.t) this.f575l;
                tVar2.f22965z = false;
                if (!tVar2.f22938A && tVar2.f22961v && !tVar2.f22939B) {
                    if (tVar2.f22962w) {
                        tVar2.f22964y = true;
                        return;
                    }
                    LiquidGlassView liquidGlassView2 = (LiquidGlassView) tVar2.f22942a.get();
                    View view2 = (View) tVar2.f22943b.get();
                    if (liquidGlassView2 != null && view2 != null && liquidGlassView2.isAttachedToWindow()) {
                        int width3 = liquidGlassView2.getWidth();
                        int height3 = liquidGlassView2.getHeight();
                        if (width3 > 0 && height3 > 0) {
                            int i49 = tVar2.f22945d;
                            int i50 = i49 * 2;
                            final int i51 = width3 + i50;
                            final int i52 = i50 + height3;
                            final int max9 = Math.max(4, i51 / 4);
                            final int max10 = Math.max(4, i52 / 4);
                            int[] iArr6 = tVar2.f22946f;
                            liquidGlassView2.getLocationOnScreen(iArr6);
                            int[] iArr7 = tVar2.g;
                            view2.getLocationOnScreen(iArr7);
                            final int i53 = iArr6[0] - i49;
                            final int i54 = iArr6[1] - i49;
                            Bitmap bitmap6 = tVar2.f22951l;
                            int i55 = tVar2.f22952m;
                            if (i55 <= 0) {
                                i55 = view2.getWidth();
                            }
                            int i56 = tVar2.f22953n;
                            if (i56 <= 0) {
                                i56 = view2.getHeight();
                            }
                            if ((i55 <= 0 || (i53 < i55 && i53 + i51 > 0)) && max9 > 0 && max10 > 0) {
                                Bitmap bitmap7 = tVar2.f22954o;
                                if (bitmap7 == null || bitmap7.isRecycled() || tVar2.f22958s != max9 || tVar2.f22959t != max10) {
                                    tVar2.b();
                                    try {
                                        tVar2.f22958s = max9;
                                        tVar2.f22959t = max10;
                                        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                        tVar2.f22954o = Bitmap.createBitmap(max9, max10, config2);
                                        tVar2.f22955p = new Canvas(tVar2.f22954o);
                                        tVar2.f22956q = Bitmap.createBitmap(max9, max10, config2);
                                        tVar2.f22957r = Bitmap.createBitmap(max9, max10, config2);
                                        z6 = false;
                                        tVar2.f22960u = 0;
                                    } catch (Throwable unused4) {
                                        tVar2.b();
                                        return;
                                    }
                                }
                                if (tVar2.f22955p != null) {
                                    tVar2.f22962w = true;
                                    tVar2.f22964y = z6;
                                    tVar2.f22963x = z6;
                                    tVar2.f22940C = SystemClock.uptimeMillis();
                                    tVar2.f22955p.save();
                                    tVar2.f22955p.drawColor(0, PorterDuff.Mode.CLEAR);
                                    if (bitmap6 != null && !bitmap6.isRecycled() && i55 > 0 && i56 > 0) {
                                        int width4 = bitmap6.getWidth();
                                        int height4 = bitmap6.getHeight();
                                        if (width4 > 0 && height4 > 0) {
                                            Bitmap bitmap8 = tVar2.f22950k;
                                            iArr = iArr7;
                                            Paint paint = tVar2.f22947h;
                                            if (bitmap8 != bitmap6 || tVar2.f22949j == null) {
                                                tVar2.f22950k = bitmap6;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                BitmapShader bitmapShader = new BitmapShader(bitmap6, tileMode, tileMode);
                                                tVar2.f22949j = bitmapShader;
                                                if (Build.VERSION.SDK_INT >= 33) {
                                                    bitmapShader.setFilterMode(2);
                                                }
                                                paint.setShader(tVar2.f22949j);
                                            }
                                            Matrix matrix = tVar2.f22948i;
                                            matrix.reset();
                                            matrix.setScale(i55 / width4, i56 / height4);
                                            matrix.postTranslate(-i53, -i54);
                                            float f11 = max9;
                                            float f12 = max10;
                                            matrix.postScale(f11 / i51, f12 / i52);
                                            tVar2.f22949j.setLocalMatrix(matrix);
                                            tVar2.f22955p.drawRect(0.0f, 0.0f, f11, f12, paint);
                                            tVar2.f22939B = true;
                                            boolean z11 = false;
                                            tVar2.f22955p.clipRect(0, 0, max9, max10);
                                            tVar2.f22955p.scale(max9 / i51, max10 / i52);
                                            tVar2.f22955p.translate((iArr[0] - i53) - view2.getScrollX(), (iArr[1] - i54) - view2.getScrollY());
                                            view2.draw(tVar2.f22955p);
                                            z11 = false;
                                            tVar2.f22939B = z11;
                                            tVar2.f22955p.restore();
                                            i14 = tVar2.f22960u;
                                            if (i14 != 0) {
                                                bitmap2 = tVar2.f22957r;
                                            } else {
                                                bitmap2 = tVar2.f22956q;
                                            }
                                            final Bitmap bitmap9 = bitmap2;
                                            if (i14 != 0) {
                                                i15 = 1;
                                            } else {
                                                i15 = 0;
                                            }
                                            m3.t.f22937E.execute(new Runnable() { // from class: m3.r
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Bitmap bitmap10;
                                                    Bitmap O5;
                                                    boolean z12;
                                                    final boolean z13;
                                                    Bitmap bitmap11;
                                                    final t tVar3 = t.this;
                                                    final Bitmap bitmap12 = bitmap9;
                                                    int i57 = max9;
                                                    int i58 = max10;
                                                    final int i59 = i15;
                                                    final int i60 = i53;
                                                    final int i61 = i54;
                                                    final int i62 = i51;
                                                    final int i63 = i52;
                                                    tVar3.getClass();
                                                    boolean z14 = false;
                                                    try {
                                                        synchronized (tVar3) {
                                                            try {
                                                                if (!tVar3.f22938A && (bitmap11 = tVar3.f22954o) != null && !bitmap11.isRecycled() && bitmap12 != null && !bitmap12.isRecycled()) {
                                                                    int i64 = tVar3.e;
                                                                    if (i64 <= 0) {
                                                                        new Canvas(bitmap12).drawBitmap(tVar3.f22954o, 0.0f, 0.0f, (Paint) null);
                                                                    } else {
                                                                        Toolkit.INSTANCE.blurInto(tVar3.f22954o, bitmap12, i64, null);
                                                                        bitmap12.setPixel(0, 0, bitmap12.getPixel(0, 0));
                                                                    }
                                                                    z14 = true;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        z13 = z14;
                                                    } catch (Throwable unused5) {
                                                        if (bitmap12 != null) {
                                                            try {
                                                                if (!bitmap12.isRecycled() && (bitmap10 = tVar3.f22954o) != null && !bitmap10.isRecycled() && (O5 = com.bumptech.glide.d.O(tVar3.f22954o, i57, i58, tVar3.e)) != null) {
                                                                    new Canvas(bitmap12).drawBitmap(O5, 0.0f, 0.0f, (Paint) null);
                                                                    if (O5 != bitmap12 && !O5.isRecycled()) {
                                                                        O5.recycle();
                                                                    }
                                                                    z12 = true;
                                                                    z13 = z12;
                                                                }
                                                            } catch (Throwable unused6) {
                                                            }
                                                        }
                                                        z12 = z14;
                                                        z13 = z12;
                                                    }
                                                    tVar3.f22944c.post(new Runnable() { // from class: m3.s
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            LiquidGlassView liquidGlassView3;
                                                            t tVar4 = t.this;
                                                            if (!tVar4.f22938A) {
                                                                tVar4.f22962w = false;
                                                                if (z13 && tVar4.f22961v && (liquidGlassView3 = (LiquidGlassView) tVar4.f22942a.get()) != null && liquidGlassView3.isAttachedToWindow()) {
                                                                    tVar4.f22960u = i59;
                                                                    if (liquidGlassView3.getBackdropManager() != null) {
                                                                        liquidGlassView3.setBackdropManager(null);
                                                                    }
                                                                    liquidGlassView3.R(bitmap12, i60, i61, false, i62, i63);
                                                                    liquidGlassView3.b0();
                                                                }
                                                                if (tVar4.f22964y && tVar4.f22961v) {
                                                                    boolean z15 = tVar4.f22963x;
                                                                    tVar4.f22964y = false;
                                                                    tVar4.f22963x = false;
                                                                    tVar4.d(z15);
                                                                }
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    iArr = iArr7;
                                    tVar2.f22939B = true;
                                    boolean z112 = false;
                                    tVar2.f22955p.clipRect(0, 0, max9, max10);
                                    tVar2.f22955p.scale(max9 / i51, max10 / i52);
                                    tVar2.f22955p.translate((iArr[0] - i53) - view2.getScrollX(), (iArr[1] - i54) - view2.getScrollY());
                                    view2.draw(tVar2.f22955p);
                                    z112 = false;
                                    tVar2.f22939B = z112;
                                    tVar2.f22955p.restore();
                                    i14 = tVar2.f22960u;
                                    if (i14 != 0) {
                                    }
                                    final Bitmap bitmap92 = bitmap2;
                                    if (i14 != 0) {
                                    }
                                    m3.t.f22937E.execute(new Runnable() { // from class: m3.r
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Bitmap bitmap10;
                                            Bitmap O5;
                                            boolean z12;
                                            final boolean z13;
                                            Bitmap bitmap11;
                                            final t tVar3 = t.this;
                                            final Bitmap bitmap12 = bitmap92;
                                            int i57 = max9;
                                            int i58 = max10;
                                            final int i59 = i15;
                                            final int i60 = i53;
                                            final int i61 = i54;
                                            final int i62 = i51;
                                            final int i63 = i52;
                                            tVar3.getClass();
                                            boolean z14 = false;
                                            try {
                                                synchronized (tVar3) {
                                                    try {
                                                        if (!tVar3.f22938A && (bitmap11 = tVar3.f22954o) != null && !bitmap11.isRecycled() && bitmap12 != null && !bitmap12.isRecycled()) {
                                                            int i64 = tVar3.e;
                                                            if (i64 <= 0) {
                                                                new Canvas(bitmap12).drawBitmap(tVar3.f22954o, 0.0f, 0.0f, (Paint) null);
                                                            } else {
                                                                Toolkit.INSTANCE.blurInto(tVar3.f22954o, bitmap12, i64, null);
                                                                bitmap12.setPixel(0, 0, bitmap12.getPixel(0, 0));
                                                            }
                                                            z14 = true;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                z13 = z14;
                                            } catch (Throwable unused5) {
                                                if (bitmap12 != null) {
                                                    try {
                                                        if (!bitmap12.isRecycled() && (bitmap10 = tVar3.f22954o) != null && !bitmap10.isRecycled() && (O5 = com.bumptech.glide.d.O(tVar3.f22954o, i57, i58, tVar3.e)) != null) {
                                                            new Canvas(bitmap12).drawBitmap(O5, 0.0f, 0.0f, (Paint) null);
                                                            if (O5 != bitmap12 && !O5.isRecycled()) {
                                                                O5.recycle();
                                                            }
                                                            z12 = true;
                                                            z13 = z12;
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                                z12 = z14;
                                                z13 = z12;
                                            }
                                            tVar3.f22944c.post(new Runnable() { // from class: m3.s
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    LiquidGlassView liquidGlassView3;
                                                    t tVar4 = t.this;
                                                    if (!tVar4.f22938A) {
                                                        tVar4.f22962w = false;
                                                        if (z13 && tVar4.f22961v && (liquidGlassView3 = (LiquidGlassView) tVar4.f22942a.get()) != null && liquidGlassView3.isAttachedToWindow()) {
                                                            tVar4.f22960u = i59;
                                                            if (liquidGlassView3.getBackdropManager() != null) {
                                                                liquidGlassView3.setBackdropManager(null);
                                                            }
                                                            liquidGlassView3.R(bitmap12, i60, i61, false, i62, i63);
                                                            liquidGlassView3.b0();
                                                        }
                                                        if (tVar4.f22964y && tVar4.f22961v) {
                                                            boolean z15 = tVar4.f22963x;
                                                            tVar4.f22964y = false;
                                                            tVar4.f22963x = false;
                                                            tVar4.d(z15);
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((RealTimeBlurView) this.f575l).j();
                return;
            case 26:
                SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = (SlidingUpWidgetsAppStyle) this.f575l;
                slidingUpWidgetsAppStyle.setVisibility(0);
                slidingUpWidgetsAppStyle.setPanelState(A3.e.f99k);
                return;
            case 27:
                ((C2012g) this.f575l).t();
                return;
            case 28:
                View view3 = ((C2011f) this.f575l).f23681k;
                if (view3.getWidth() > 0 && view3.getHeight() > 0) {
                    view3.setPivotX(((((float) Math.random()) * 0.3f) + 0.35f) * view3.getWidth());
                    view3.setPivotY(((((float) Math.random()) * 0.3f) + 0.35f) * view3.getHeight());
                    return;
                }
                return;
            default:
                ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f575l).m0();
                return;
        }
    }
}
