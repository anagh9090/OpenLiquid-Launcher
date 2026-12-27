package com.luutinhit.launcher6.appslibrary;

import android.os.Build;
import android.view.View;
import android.widget.Toast;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.N1;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import h4.InterfaceC1795b;
import i3.C1835i;
import j3.C1842a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import w3.M;

/* loaded from: classes.dex */
public final class l implements N1, f4.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f17715k;

    public /* synthetic */ l(n nVar) {
        this.f17715k = nVar;
    }

    @Override // f4.b
    public void a(Object obj) {
        String[] strArr;
        int[] iArr;
        char upperCase;
        ArrayList arrayList = (ArrayList) obj;
        Thread.currentThread().getName();
        n nVar = this.f17715k;
        z zVar = nVar.f17749z;
        BouncyRecyclerView bouncyRecyclerView = nVar.f17736m;
        if (zVar != null) {
            bouncyRecyclerView.k0(zVar);
        }
        while (bouncyRecyclerView.getItemDecorationCount() > 0) {
            int itemDecorationCount = bouncyRecyclerView.getItemDecorationCount();
            if (itemDecorationCount > 0) {
                bouncyRecyclerView.k0(bouncyRecyclerView.V(0));
            } else {
                throw new IndexOutOfBoundsException(Up.j(itemDecorationCount, "0 is an invalid index for size "));
            }
        }
        C1835i c1835i = new C1835i(arrayList);
        nVar.f17748y = c1835i;
        c1835i.f21857p = nVar;
        bouncyRecyclerView.setAdapter(c1835i);
        if (bouncyRecyclerView.getItemDecorationCount() == 0) {
            z zVar2 = new z(nVar.f17748y);
            nVar.f17749z = zVar2;
            bouncyRecyclerView.l(zVar2);
        }
        IndexBarView indexBarView = nVar.f17738o;
        indexBarView.getClass();
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            char c6 = 0;
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                C1842a c1842a = (C1842a) obj2;
                if (c1842a != null && !c1842a.a().trim().isEmpty() && (upperCase = Character.toUpperCase(c1842a.a().trim().charAt(0))) != c6) {
                    arrayList2.add(String.valueOf(upperCase));
                    c6 = upperCase;
                }
            }
            strArr = (String[]) arrayList2.toArray(new String[0]);
        } else {
            strArr = new String[]{"#"};
        }
        if (arrayList != null && !arrayList.isEmpty() && strArr != null && strArr.length != 0) {
            int length = strArr.length;
            iArr = new int[length];
            Arrays.fill(iArr, -1);
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                C1842a c1842a2 = (C1842a) arrayList.get(i7);
                if (c1842a2 != null && !c1842a2.a().trim().isEmpty()) {
                    char upperCase2 = Character.toUpperCase(c1842a2.a().trim().charAt(0));
                    int i8 = 0;
                    while (true) {
                        if (i8 >= strArr.length) {
                            break;
                        }
                        if (strArr[i8].charAt(0) == upperCase2 && iArr[i8] == -1) {
                            iArr[i8] = i7;
                            break;
                        }
                        i8++;
                    }
                }
            }
            for (int i9 = 0; i9 < length; i9++) {
                if (iArr[i9] == -1) {
                    iArr[i9] = 0;
                }
            }
        } else {
            iArr = new int[]{0};
        }
        indexBarView.setLetters(strArr);
        indexBarView.setOnLetterChangeListener(new m(this, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        this.f17715k.f17722E = (AtomicReference) interfaceC1795b;
    }

    @Override // com.luutinhit.launcher6.N1
    public void g(boolean z5) {
        boolean z6;
        RealTimeBlurView realTimeBlurView;
        n nVar = this.f17715k;
        if (nVar.f17733P != M.f24670x) {
            nVar.W();
        }
        n nVar2 = this.f17715k;
        if (nVar2.f17734k != null && (realTimeBlurView = nVar2.f17742s) != null) {
            realTimeBlurView.setBitmapBackground(nVar2.Y());
            this.f17715k.f17742s.j();
        }
        n nVar3 = this.f17715k;
        nVar3.L();
        e eVar = nVar3.f17728K;
        if (eVar != null) {
            Launcher launcher = nVar3.f17734k;
            if (launcher != null && launcher.isDarkMode) {
                z6 = true;
            } else {
                z6 = false;
            }
            eVar.b(z6, Launcher.isUseLiquidGlass);
            if (nVar3.f17728K.c()) {
                nVar3.I(nVar3.f17728K);
                nVar3.b0();
            }
        }
        this.f17715k.d0(true);
    }

    @Override // com.luutinhit.launcher6.N1
    public void i() {
        this.f17715k.K();
    }

    @Override // com.luutinhit.launcher6.N1
    public void o(float f6) {
        float f7;
        float f8;
        boolean z5;
        SearchBoxBackground searchBoxBackground;
        m3.t tVar;
        e eVar;
        n nVar = this.f17715k;
        if (nVar.f17734k != null) {
            RealTimeBlurView realTimeBlurView = nVar.f17742s;
            if (nVar.isRtl()) {
                f7 = f6 - this.f17715k.f17734k.screenWidth;
            } else {
                f7 = this.f17715k.f17734k.screenWidth + f6;
            }
            realTimeBlurView.n(f7, this.f17715k.isRtl());
            if (this.f17715k.f17734k.screenWidth > 0) {
                f8 = Math.min(1.0f, Math.abs(f6) / this.f17715k.f17734k.screenWidth);
            } else {
                f8 = 0.0f;
            }
            try {
                f8 = this.f17715k.f17720C.getInterpolation(f8);
            } catch (Throwable th) {
                th.getMessage();
            }
            this.f17715k.f17734k.showBlurWallpaperBackground(f8);
            boolean K5 = M.K();
            if (Launcher.isUseLiquidGlass || K5) {
                if (Math.abs(f6) > 0.5f && Math.abs(Math.abs(f6) - this.f17715k.f17734k.screenWidth) > 0.5f) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (this.f17715k.f17735l != null) {
                    for (int i6 = 0; i6 < this.f17715k.f17735l.getChildCount(); i6++) {
                        View childAt = this.f17715k.f17735l.getChildAt(i6);
                        if (childAt instanceof AppsLibraryItemFull) {
                            AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) childAt;
                            appsLibraryItemFull.getClass();
                            if (Launcher.isUseLiquidGlass) {
                                appsLibraryItemFull.b0();
                            }
                            if (M.K()) {
                                appsLibraryItemFull.j0(z5);
                            }
                        }
                    }
                }
                if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f17715k.f17743t) != null) {
                    searchBoxBackground.b0();
                    if (this.f17715k.P() && (eVar = this.f17715k.f17728K) != null && eVar.c()) {
                        this.f17715k.b0();
                        return;
                    }
                    n nVar2 = this.f17715k;
                    if (nVar2.f17724G && Build.VERSION.SDK_INT < 33 && (tVar = nVar2.f17727J) != null) {
                        tVar.d(false);
                    }
                }
            }
        }
    }

    @Override // f4.b
    public void onError(Throwable th) {
        Toast.makeText(this.f17715k.f17734k, R.string.action_move_to_workspace, 1).show();
    }

    @Override // com.luutinhit.launcher6.N1
    public void p() {
        n nVar = this.f17715k;
        Launcher launcher = nVar.f17734k;
        if (launcher != null && launcher.isShaking()) {
            nVar.f17734k.cancelShakingAnimation();
        }
    }

    @Override // f4.b
    public void d() {
    }
}
