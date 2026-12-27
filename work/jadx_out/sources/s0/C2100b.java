package s0;

import android.content.Context;
import d1.C1708b;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import k0.AbstractC1854a;
import w0.InterfaceC2174a;

/* renamed from: s0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2100b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f23912a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23913b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC2174a f23914c;

    /* renamed from: d, reason: collision with root package name */
    public final C1708b f23915d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23916f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f23917h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f23918i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f23919j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f23920k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f23921l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f23922m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f23923n;

    public C2100b(Context context, String str, InterfaceC2174a interfaceC2174a, C1708b c1708b, ArrayList arrayList, boolean z5, int i6, Executor executor, Executor executor2, boolean z6, boolean z7, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        I4.d.e(context, "context");
        I4.d.e(c1708b, "migrationContainer");
        AbstractC1854a.q(i6, "journalMode");
        I4.d.e(executor, "queryExecutor");
        I4.d.e(executor2, "transactionExecutor");
        I4.d.e(arrayList2, "typeConverters");
        I4.d.e(arrayList3, "autoMigrationSpecs");
        this.f23912a = context;
        this.f23913b = str;
        this.f23914c = interfaceC2174a;
        this.f23915d = c1708b;
        this.e = arrayList;
        this.f23916f = z5;
        this.g = i6;
        this.f23917h = executor;
        this.f23918i = executor2;
        this.f23919j = z6;
        this.f23920k = z7;
        this.f23921l = linkedHashSet;
        this.f23922m = arrayList2;
        this.f23923n = arrayList3;
    }
}
