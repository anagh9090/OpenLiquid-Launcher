package com.luutinhit.launcherios.themestudio;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20459k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ PopularThemesActivity f20460l;

    public /* synthetic */ a(PopularThemesActivity popularThemesActivity, int i6) {
        this.f20459k = i6;
        this.f20460l = popularThemesActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20459k) {
            case 0:
                PopularThemesActivity popularThemesActivity = this.f20460l;
                popularThemesActivity.f20373H.post(new a(popularThemesActivity, 1));
                return;
            default:
                PopularThemesActivity popularThemesActivity2 = this.f20460l;
                if (!popularThemesActivity2.f20399i0 && popularThemesActivity2.f20394c0 != null) {
                    popularThemesActivity2.F();
                    O3.e eVar = popularThemesActivity2.f20394c0;
                    eVar.f2360v++;
                    eVar.f2359u.clear();
                    eVar.f2358t.evictAll();
                    eVar.f();
                    return;
                }
                return;
        }
    }
}
