package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class AG {

    /* renamed from: a, reason: collision with root package name */
    public final C1522zG f7174a;

    public AG(C1522zG c1522zG) {
        this.f7174a = c1522zG;
    }

    public final void a() {
        try {
            ((AG) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(InterfaceC0349Pf.class).newInstance(this.f7174a)).a();
        } catch (Exception e) {
            if (e instanceof C0331Mf) {
                throw ((C0331Mf) e);
            }
            throw new Exception(e);
        }
    }
}
