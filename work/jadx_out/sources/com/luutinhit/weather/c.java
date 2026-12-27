package com.luutinhit.weather;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20868k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherActivity f20869l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f20870m;

    public /* synthetic */ c(WeatherActivity weatherActivity, int i6, int i7) {
        this.f20868k = i7;
        this.f20869l = weatherActivity;
        this.f20870m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20868k) {
            case 0:
                WeatherActivity weatherActivity = this.f20869l;
                Y3.b bVar = weatherActivity.f20798T;
                int i6 = weatherActivity.f20803Y;
                int i7 = weatherActivity.f20804Z;
                bVar.getClass();
                int i8 = this.f20870m;
                if (i8 < 1) {
                    i8 = 1;
                }
                bVar.f4118o = i8;
                bVar.f4116m = i6;
                bVar.f4117n = i7;
                bVar.a();
                return;
            case 1:
                this.f20869l.f20800V.setSnowCount(this.f20870m);
                return;
            default:
                WeatherActivity weatherActivity2 = this.f20869l;
                Y3.b bVar2 = weatherActivity2.f20799U;
                int i9 = weatherActivity2.f20803Y;
                int i10 = weatherActivity2.f20804Z;
                bVar2.getClass();
                int i11 = this.f20870m;
                if (i11 < 1) {
                    i11 = 1;
                }
                bVar2.f4118o = i11;
                bVar2.f4116m = i9;
                bVar2.f4117n = i10;
                bVar2.a();
                weatherActivity2.f20799U.setWaterRadius(6.0f);
                weatherActivity2.f20799U.setMaxAlpha(0.5f);
                weatherActivity2.f20799U.setMaxLength(20.0f);
                weatherActivity2.f20799U.setMaxSpeed(20);
                return;
        }
    }
}
