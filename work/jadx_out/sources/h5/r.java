package h5;

import java.io.IOException;

/* loaded from: classes.dex */
public final class r extends d5.j {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1814s f21796l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1814s c1814s, d5.h hVar) {
        super(hVar);
        this.f21796l = c1814s;
    }

    @Override // d5.v
    public final long m(d5.f fVar, long j6) {
        try {
            return this.f21226k.m(fVar, 8192L);
        } catch (IOException e) {
            this.f21796l.f21799n = e;
            throw e;
        }
    }
}
