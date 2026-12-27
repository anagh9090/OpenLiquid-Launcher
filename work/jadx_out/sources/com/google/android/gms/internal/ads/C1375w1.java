package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1375w1 implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15091a;

    public /* synthetic */ C1375w1(int i6) {
        this.f15091a = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final Object a(Object obj) {
        Qo qo;
        Collection bu;
        int i6 = 5;
        int i7 = 3;
        String str = null;
        switch (this.f15091a) {
            case 0:
                return (E1) obj;
            case 1:
                return (E1) obj;
            case 2:
                Throwable th = (Throwable) obj;
                C0726h9 c0726h9 = AbstractC0900l9.f12892a;
                if (((Boolean) U7.f10387i.t()).booleanValue()) {
                    A1.r.f67A.g.i("prepareClickUrl.attestation1", th);
                }
                return "failure_click_attok";
            case 3:
                List list = C0364Sc.f10138l;
                return null;
            case 4:
                return "failure_click_attok";
            case 5:
                return new Wg((List) obj);
            case 6:
                return new Wg((Sg) obj);
            case 7:
                ArrayList arrayList = new ArrayList();
                for (BinderC1031o8 binderC1031o8 : (List) obj) {
                    if (binderC1031o8 != null) {
                        arrayList.add(binderC1031o8);
                    }
                }
                return arrayList;
            case 8:
                ArrayList arrayList2 = new ArrayList();
                for (C0962mk c0962mk : (List) obj) {
                    if (c0962mk != null) {
                        arrayList2.add(c0962mk);
                    }
                }
                return arrayList2;
            case 9:
                return Collections.singletonList(At.Q((Cj) obj));
            case 10:
                ArrayList arrayList3 = (ArrayList) obj;
                if (arrayList3.isEmpty()) {
                    return null;
                }
                return new Wo(1, arrayList3);
            case 11:
                Q1.b bVar = (Q1.b) obj;
                return new C0573dp(bVar.f2701a, bVar.f2702b, 0);
            case 12:
                K1.n nVar = (K1.n) obj;
                if (nVar != null) {
                    qo = new Qo(nVar.f1958a, i7);
                } else {
                    qo = new Qo(str, i7);
                }
                return qo;
            case 13:
                E1.k.f();
                return new Qo(str, i7);
            case 14:
                return new Qo((String) obj, 4);
            case 15:
                String str2 = (String) obj;
                if (str2 == null) {
                    return null;
                }
                return new Qo(str2, i6);
            case 16:
                return new Xo(5, (Bundle) obj);
            case 17:
                String str3 = (String) obj;
                if (str3 == null) {
                    return null;
                }
                return new Qo(str3, 6);
            case 18:
                return null;
            case 19:
                return (C0750hq) obj;
            case 20:
                String str4 = ((Fq) obj).f8225a;
                if (TextUtils.isEmpty(str4)) {
                    return "";
                }
                if (E1.j.c()) {
                    return "fakeForAdDebugLog";
                }
                return str4;
            case C0898l7.zzm /* 21 */:
                String str5 = ((Fq) obj).f8226b;
                if (TextUtils.isEmpty(str5)) {
                    return "";
                }
                if (E1.j.c()) {
                    return "fakeForAdDebugLog";
                }
                return str5;
            case 22:
                return new HD((C1537zo) obj);
            case 23:
                return ((F) obj).f().getClass().getSimpleName();
            case 24:
                VF d6 = ((InterfaceC1345vF) obj).d();
                C1375w1 c1375w1 = new C1375w1(25);
                Iu iu = d6.f10613b;
                if (AbstractC1854a.v(iu)) {
                    bu = new Au(iu, c1375w1);
                } else {
                    bu = new Bu(iu, c1375w1);
                }
                return AbstractC1191ru.m(bu);
            default:
                VF vf = VF.f10611d;
                return Integer.valueOf(((C1219se) obj).f14106c);
        }
    }
}
