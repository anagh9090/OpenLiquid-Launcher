package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0413a2 implements Ul {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11288k = 3;

    /* renamed from: l, reason: collision with root package name */
    public int f11289l;

    /* renamed from: m, reason: collision with root package name */
    public long f11290m;

    /* renamed from: n, reason: collision with root package name */
    public Object f11291n;

    public /* synthetic */ C0413a2() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0184  */
    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1k(Object obj) {
        boolean z5;
        Bitmap bitmap;
        switch (this.f11288k) {
            case 0:
                T1 t12 = (T1) obj;
                C0457b2 c0457b2 = (C0457b2) this.f11291n;
                K.w(c0457b2.f11413h);
                AbstractC1191ru abstractC1191ru = t12.f10264a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC1191ru.size());
                int i6 = 0;
                C1104pu listIterator = abstractC1191ru.listIterator(0);
                while (listIterator.hasNext()) {
                    C0916li c0916li = (C0916li) listIterator.next();
                    c0916li.getClass();
                    Bundle bundle = new Bundle();
                    CharSequence charSequence = c0916li.f12990a;
                    if (charSequence != null) {
                        bundle.putCharSequence(C0916li.f12979p, charSequence);
                        if (charSequence instanceof Spanned) {
                            Spanned spanned = (Spanned) charSequence;
                            String str = Di.f7777a;
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            for (Wi wi : (Wi[]) spanned.getSpans(i6, spanned.length(), Wi.class)) {
                                wi.getClass();
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(Wi.f10839c, wi.f10841a);
                                bundle2.putInt(Wi.f10840d, wi.f10842b);
                                arrayList2.add(Di.a(spanned, wi, 1, bundle2));
                            }
                            for (C0873kj c0873kj : (C0873kj[]) spanned.getSpans(0, spanned.length(), C0873kj.class)) {
                                c0873kj.getClass();
                                Bundle bundle3 = new Bundle();
                                bundle3.putInt(C0873kj.f12813d, c0873kj.f12815a);
                                bundle3.putInt(C0873kj.e, c0873kj.f12816b);
                                bundle3.putInt(C0873kj.f12814f, c0873kj.f12817c);
                                arrayList2.add(Di.a(spanned, c0873kj, 2, bundle3));
                            }
                            for (Ki ki : (Ki[]) spanned.getSpans(0, spanned.length(), Ki.class)) {
                                arrayList2.add(Di.a(spanned, ki, 3, null));
                            }
                            if (!arrayList2.isEmpty()) {
                                bundle.putParcelableArrayList(C0916li.f12980q, arrayList2);
                            }
                            bundle.putSerializable(C0916li.f12981r, c0916li.f12991b);
                            bundle.putSerializable(C0916li.f12982s, c0916li.f12992c);
                            bundle.putFloat(C0916li.f12984u, c0916li.e);
                            bundle.putInt(C0916li.f12985v, c0916li.f12994f);
                            bundle.putInt(C0916li.f12986w, c0916li.g);
                            bundle.putFloat(C0916li.f12987x, c0916li.f12995h);
                            bundle.putInt(C0916li.f12988y, c0916li.f12996i);
                            bundle.putInt(C0916li.f12989z, c0916li.f12999l);
                            bundle.putFloat(C0916li.f12972A, c0916li.f13000m);
                            bundle.putFloat(C0916li.f12973B, c0916li.f12997j);
                            bundle.putFloat(C0916li.f12974C, c0916li.f12998k);
                            bundle.putBoolean(C0916li.f12976E, false);
                            bundle.putInt(C0916li.f12975D, -16777216);
                            bundle.putInt(C0916li.f12977F, c0916li.f13001n);
                            bundle.putFloat(C0916li.f12978G, c0916li.f13002o);
                            bitmap = c0916li.f12993d;
                            if (bitmap == null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                K.W(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                                bundle.putByteArray(C0916li.f12983t, byteArrayOutputStream.toByteArray());
                            }
                            arrayList.add(bundle);
                            i6 = 0;
                        }
                    }
                    bundle.putSerializable(C0916li.f12981r, c0916li.f12991b);
                    bundle.putSerializable(C0916li.f12982s, c0916li.f12992c);
                    bundle.putFloat(C0916li.f12984u, c0916li.e);
                    bundle.putInt(C0916li.f12985v, c0916li.f12994f);
                    bundle.putInt(C0916li.f12986w, c0916li.g);
                    bundle.putFloat(C0916li.f12987x, c0916li.f12995h);
                    bundle.putInt(C0916li.f12988y, c0916li.f12996i);
                    bundle.putInt(C0916li.f12989z, c0916li.f12999l);
                    bundle.putFloat(C0916li.f12972A, c0916li.f13000m);
                    bundle.putFloat(C0916li.f12973B, c0916li.f12997j);
                    bundle.putFloat(C0916li.f12974C, c0916li.f12998k);
                    bundle.putBoolean(C0916li.f12976E, false);
                    bundle.putInt(C0916li.f12975D, -16777216);
                    bundle.putInt(C0916li.f12977F, c0916li.f13001n);
                    bundle.putFloat(C0916li.f12978G, c0916li.f13002o);
                    bitmap = c0916li.f12993d;
                    if (bitmap == null) {
                    }
                    arrayList.add(bundle);
                    i6 = 0;
                }
                Bundle bundle4 = new Bundle();
                bundle4.putParcelableArrayList("c", arrayList);
                bundle4.putLong("d", t12.f10266c);
                Parcel obtain = Parcel.obtain();
                obtain.writeBundle(bundle4);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                int length = marshall.length;
                C0660fo c0660fo = c0457b2.f11410c;
                c0660fo.g(length, marshall);
                c0457b2.f11408a.f(length, c0660fo);
                long j6 = this.f11290m;
                long j7 = t12.f10265b;
                if (j7 == -9223372036854775807L) {
                    if (c0457b2.f11413h.f7134q == Long.MAX_VALUE) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    K.W(z5);
                } else {
                    long j8 = c0457b2.f11413h.f7134q;
                    if (j8 == Long.MAX_VALUE) {
                        j6 += j7;
                    } else {
                        j6 = j7 + j8;
                    }
                }
                c0457b2.f11408a.e(j6, this.f11289l, length, 0, null);
                return;
            default:
                ((ED) obj).b((DD) this.f11291n, this.f11289l, this.f11290m);
                return;
        }
    }

    public /* synthetic */ C0413a2(C0457b2 c0457b2, long j6, int i6) {
        this.f11291n = c0457b2;
        this.f11290m = j6;
        this.f11289l = i6;
    }

    public /* synthetic */ C0413a2(DD dd, int i6, long j6, long j7) {
        this.f11291n = dd;
        this.f11289l = i6;
        this.f11290m = j6;
    }

    public C0413a2(CA ca) {
        ca.getClass();
    }
}
