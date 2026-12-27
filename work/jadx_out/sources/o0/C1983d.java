package o0;

import O.n0;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;

/* renamed from: o0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1983d extends f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23252b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1983d(TopicsManager topicsManager, int i6) {
        super(topicsManager);
        this.f23252b = i6;
    }

    @Override // o0.f
    public GetTopicsRequest a(C1980a c1980a) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest.Builder shouldRecordObservation;
        GetTopicsRequest build;
        switch (this.f23252b) {
            case 1:
                I4.d.e(c1980a, "request");
                adsSdkName = n0.e().setAdsSdkName("com.google.android.gms.ads");
                shouldRecordObservation = adsSdkName.setShouldRecordObservation(c1980a.f23247a);
                build = shouldRecordObservation.build();
                I4.d.d(build, "Builder()\n            .s…ion)\n            .build()");
                return build;
            default:
                return super.a(c1980a);
        }
    }
}
