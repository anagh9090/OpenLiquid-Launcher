package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class Nu implements Map, Serializable {

    /* renamed from: q, reason: collision with root package name */
    public static final Nu f9516q = new Nu(null, new Object[0], 0);

    /* renamed from: k, reason: collision with root package name */
    public transient Ku f9517k;

    /* renamed from: l, reason: collision with root package name */
    public transient Lu f9518l;

    /* renamed from: m, reason: collision with root package name */
    public transient Mu f9519m;

    /* renamed from: n, reason: collision with root package name */
    public final transient Object f9520n;

    /* renamed from: o, reason: collision with root package name */
    public final transient Object[] f9521o;

    /* renamed from: p, reason: collision with root package name */
    public final transient int f9522p;

    public Nu(Object obj, Object[] objArr, int i6) {
        this.f9520n = obj;
        this.f9521o = objArr;
        this.f9522p = i6;
    }

    public static Nu a(HashMap hashMap) {
        int i6;
        int size;
        Object[] objArr;
        int length;
        int size2;
        Set<Map.Entry> entrySet = hashMap.entrySet();
        boolean z5 = entrySet instanceof Collection;
        if (z5) {
            i6 = entrySet.size();
        } else {
            i6 = 4;
        }
        O3 o32 = new O3(i6);
        if (z5 && (size2 = (size = entrySet.size()) + size) > (length = (objArr = (Object[]) o32.f9555m).length)) {
            o32.f9555m = Arrays.copyOf(objArr, AbstractC0928lu.d(length, size2));
        }
        for (Map.Entry entry : entrySet) {
            o32.c(entry.getKey(), entry.getValue());
        }
        return o32.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0194  */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Nu c(int i6, Object[] objArr, O3 o32) {
        char c6;
        char c7;
        char c8;
        short[] sArr;
        boolean z5;
        int i7 = i6;
        Object[] objArr2 = objArr;
        if (i7 == 0) {
            return f9516q;
        }
        int i8 = 1;
        Object obj = null;
        if (i7 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new Nu(null, objArr2, 1);
        }
        Ct.z(i7, objArr2.length >> 1);
        int k5 = AbstractC1323uu.k(i7);
        if (i7 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            i7 = 1;
            c6 = 1;
            c7 = 0;
        } else {
            int i9 = k5 - 1;
            if (k5 <= 128) {
                byte[] bArr = new byte[k5];
                Arrays.fill(bArr, (byte) -1);
                int i10 = 0;
                int i11 = 0;
                while (i10 < i7) {
                    int i12 = i11 + i11;
                    int i13 = i10 + i10;
                    Object obj2 = objArr2[i13];
                    Objects.requireNonNull(obj2);
                    Object obj3 = objArr2[i13 ^ i8];
                    Objects.requireNonNull(obj3);
                    int a6 = At.a(obj2.hashCode());
                    while (true) {
                        int i14 = a6 & i9;
                        int i15 = bArr[i14] & 255;
                        if (i15 == 255) {
                            bArr[i14] = (byte) i12;
                            if (i11 < i10) {
                                objArr2[i12] = obj2;
                                objArr2[i12 ^ 1] = obj3;
                            }
                            i11++;
                        } else {
                            if (obj2.equals(objArr2[i15])) {
                                int i16 = i15 ^ 1;
                                Object obj4 = objArr2[i16];
                                Objects.requireNonNull(obj4);
                                obj = new C1235su(obj2, obj3, obj4);
                                objArr2[i16] = obj3;
                                break;
                            }
                            a6 = i14 + 1;
                        }
                    }
                    i10++;
                    i8 = 1;
                }
                c6 = 1;
                c7 = 0;
                if (i11 == i7) {
                    obj = bArr;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i11), obj};
                    obj = sArr;
                }
            } else {
                c6 = 1;
                c7 = 0;
                if (k5 <= 32768) {
                    sArr = new short[k5];
                    Arrays.fill(sArr, (short) -1);
                    int i17 = 0;
                    for (int i18 = 0; i18 < i7; i18++) {
                        int i19 = i17 + i17;
                        int i20 = i18 + i18;
                        Object obj5 = objArr2[i20];
                        Objects.requireNonNull(obj5);
                        Object obj6 = objArr2[i20 ^ 1];
                        Objects.requireNonNull(obj6);
                        int a7 = At.a(obj5.hashCode());
                        while (true) {
                            int i21 = a7 & i9;
                            char c9 = (char) sArr[i21];
                            if (c9 == 65535) {
                                sArr[i21] = (short) i19;
                                if (i17 < i18) {
                                    objArr2[i19] = obj5;
                                    objArr2[i19 ^ 1] = obj6;
                                }
                                i17++;
                            } else {
                                if (obj5.equals(objArr2[c9])) {
                                    int i22 = c9 ^ 1;
                                    Object obj7 = objArr2[i22];
                                    Objects.requireNonNull(obj7);
                                    C1235su c1235su = new C1235su(obj5, obj6, obj7);
                                    objArr2[i22] = obj6;
                                    obj = c1235su;
                                    break;
                                }
                                a7 = i21 + 1;
                            }
                        }
                    }
                    if (i17 != i7) {
                        obj = new Object[]{sArr, Integer.valueOf(i17), obj};
                    }
                    obj = sArr;
                } else {
                    int[] iArr = new int[k5];
                    Arrays.fill(iArr, -1);
                    int i23 = 0;
                    for (int i24 = 0; i24 < i7; i24++) {
                        int i25 = i23 + i23;
                        int i26 = i24 + i24;
                        Object obj8 = objArr2[i26];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArr2[i26 ^ 1];
                        Objects.requireNonNull(obj9);
                        int a8 = At.a(obj8.hashCode());
                        while (true) {
                            int i27 = a8 & i9;
                            int i28 = iArr[i27];
                            if (i28 == -1) {
                                iArr[i27] = i25;
                                if (i23 < i24) {
                                    objArr2[i25] = obj8;
                                    objArr2[i25 ^ 1] = obj9;
                                }
                                i23++;
                            } else {
                                if (obj8.equals(objArr2[i28])) {
                                    int i29 = i28 ^ 1;
                                    Object obj10 = objArr2[i29];
                                    Objects.requireNonNull(obj10);
                                    C1235su c1235su2 = new C1235su(obj8, obj9, obj10);
                                    objArr2[i29] = obj9;
                                    obj = c1235su2;
                                    break;
                                }
                                a8 = i27 + 1;
                            }
                        }
                    }
                    c8 = 2;
                    if (i23 == i7) {
                        obj = iArr;
                    } else {
                        obj = new Object[]{iArr, Integer.valueOf(i23), obj};
                    }
                    z5 = obj instanceof Object[];
                    Object obj11 = obj;
                    if (z5) {
                        Object[] objArr3 = (Object[]) obj;
                        C1235su c1235su3 = (C1235su) objArr3[c8];
                        if (o32 != null) {
                            o32.f9556n = c1235su3;
                            Object obj12 = objArr3[c7];
                            int intValue = ((Integer) objArr3[c6]).intValue();
                            objArr2 = Arrays.copyOf(objArr2, intValue + intValue);
                            obj11 = obj12;
                            i7 = intValue;
                        } else {
                            throw c1235su3.a();
                        }
                    }
                    return new Nu(obj11, objArr2, i7);
                }
            }
        }
        c8 = 2;
        z5 = obj instanceof Object[];
        Object obj112 = obj;
        if (z5) {
        }
        return new Nu(obj112, objArr2, i7);
    }

    @Override // java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC1323uu entrySet() {
        Ku ku = this.f9517k;
        if (ku == null) {
            Ku ku2 = new Ku(this, this.f9521o, this.f9522p);
            this.f9517k = ku2;
            return ku2;
        }
        return ku;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Mu mu = this.f9519m;
        if (mu == null) {
            mu = new Mu(1, this.f9522p, this.f9521o);
            this.f9519m = mu;
        }
        return mu.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return At.x(obj, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i6 = this.f9522p;
            Object[] objArr = this.f9521o;
            if (i6 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.f9520n;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int a6 = At.a(obj.hashCode());
                        while (true) {
                            int i7 = a6 & length;
                            int i8 = bArr[i7] & 255;
                            if (i8 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i8])) {
                                obj2 = objArr[i8 ^ 1];
                                break;
                            }
                            a6 = i7 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int a7 = At.a(obj.hashCode());
                        while (true) {
                            int i9 = a7 & length2;
                            char c6 = (char) sArr[i9];
                            if (c6 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c6])) {
                                obj2 = objArr[c6 ^ 1];
                                break;
                            }
                            a7 = i9 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int a8 = At.a(obj.hashCode());
                        while (true) {
                            int i10 = a8 & length3;
                            int i11 = iArr[i10];
                            if (i11 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i11])) {
                                obj2 = objArr[i11 ^ 1];
                                break;
                            }
                            a8 = i10 + 1;
                        }
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return At.b(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        Lu lu = this.f9518l;
        if (lu == null) {
            Lu lu2 = new Lu(this, new Mu(0, this.f9522p, this.f9521o));
            this.f9518l = lu2;
            return lu2;
        }
        return lu;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f9522p;
    }

    public final String toString() {
        int i6 = this.f9522p;
        Ct.l(i6, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(i6 * 8, 1073741824L));
        sb.append('{');
        Iterator it = ((Ku) entrySet()).iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z5) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z5 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        Mu mu = this.f9519m;
        if (mu == null) {
            Mu mu2 = new Mu(1, this.f9522p, this.f9521o);
            this.f9519m = mu2;
            return mu2;
        }
        return mu;
    }
}
