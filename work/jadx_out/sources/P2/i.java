package P2;

/* loaded from: classes.dex */
public final class i extends e2.e {
    @Override // e2.e
    public final void r(u uVar, float f6, float f7) {
        uVar.d(f7 * f6, 180.0f, 90.0f);
        float f8 = f7 * 2.0f * f6;
        q qVar = new q(0.0f, 0.0f, f8, f8);
        qVar.f2485f = 180.0f;
        qVar.g = 90.0f;
        uVar.f2494f.add(qVar);
        o oVar = new o(qVar);
        uVar.a(180.0f);
        uVar.g.add(oVar);
        uVar.f2493d = 270.0f;
        float f9 = (0.0f + f8) * 0.5f;
        float f10 = (f8 - 0.0f) / 2.0f;
        double d6 = 270.0f;
        uVar.f2491b = (((float) Math.cos(Math.toRadians(d6))) * f10) + f9;
        uVar.f2492c = (f10 * ((float) Math.sin(Math.toRadians(d6)))) + f9;
    }
}
