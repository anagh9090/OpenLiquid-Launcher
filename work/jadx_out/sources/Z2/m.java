package Z2;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* loaded from: classes.dex */
public final class m extends AbstractMap implements Serializable {

    /* renamed from: s, reason: collision with root package name */
    public static final B.j f4368s = new B.j(5);

    /* renamed from: k, reason: collision with root package name */
    public final Comparator f4369k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4370l;

    /* renamed from: m, reason: collision with root package name */
    public l f4371m;

    /* renamed from: n, reason: collision with root package name */
    public int f4372n;

    /* renamed from: o, reason: collision with root package name */
    public int f4373o;

    /* renamed from: p, reason: collision with root package name */
    public final l f4374p;

    /* renamed from: q, reason: collision with root package name */
    public k f4375q;

    /* renamed from: r, reason: collision with root package name */
    public k f4376r;

    public m(boolean z5) {
        B.j jVar = f4368s;
        this.f4372n = 0;
        this.f4373o = 0;
        this.f4369k = jVar;
        this.f4370l = z5;
        this.f4374p = new l(z5);
    }

    public final l a(Object obj, boolean z5) {
        int i6;
        l lVar;
        Comparable comparable;
        l lVar2;
        l lVar3 = this.f4371m;
        B.j jVar = f4368s;
        Comparator comparator = this.f4369k;
        if (lVar3 != null) {
            if (comparator == jVar) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                Object obj2 = lVar3.f4364p;
                if (comparable != null) {
                    i6 = comparable.compareTo(obj2);
                } else {
                    i6 = comparator.compare(obj, obj2);
                }
                if (i6 == 0) {
                    return lVar3;
                }
                if (i6 < 0) {
                    lVar2 = lVar3.f4360l;
                } else {
                    lVar2 = lVar3.f4361m;
                }
                if (lVar2 == null) {
                    break;
                }
                lVar3 = lVar2;
            }
        } else {
            i6 = 0;
        }
        l lVar4 = lVar3;
        if (!z5) {
            return null;
        }
        l lVar5 = this.f4374p;
        if (lVar4 == null) {
            if (comparator == jVar && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            lVar = new l(this.f4370l, lVar4, obj, lVar5, lVar5.f4363o);
            this.f4371m = lVar;
        } else {
            lVar = new l(this.f4370l, lVar4, obj, lVar5, lVar5.f4363o);
            if (i6 < 0) {
                lVar4.f4360l = lVar;
            } else {
                lVar4.f4361m = lVar;
            }
            b(lVar4, true);
        }
        this.f4372n++;
        this.f4373o++;
        return lVar;
    }

    public final void b(l lVar, boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        while (lVar != null) {
            l lVar2 = lVar.f4360l;
            l lVar3 = lVar.f4361m;
            int i10 = 0;
            if (lVar2 != null) {
                i6 = lVar2.f4367s;
            } else {
                i6 = 0;
            }
            if (lVar3 != null) {
                i7 = lVar3.f4367s;
            } else {
                i7 = 0;
            }
            int i11 = i6 - i7;
            if (i11 == -2) {
                l lVar4 = lVar3.f4360l;
                l lVar5 = lVar3.f4361m;
                if (lVar5 != null) {
                    i9 = lVar5.f4367s;
                } else {
                    i9 = 0;
                }
                if (lVar4 != null) {
                    i10 = lVar4.f4367s;
                }
                int i12 = i10 - i9;
                if (i12 != -1 && (i12 != 0 || z5)) {
                    f(lVar3);
                    e(lVar);
                } else {
                    e(lVar);
                }
                if (z5) {
                    return;
                }
            } else if (i11 == 2) {
                l lVar6 = lVar2.f4360l;
                l lVar7 = lVar2.f4361m;
                if (lVar7 != null) {
                    i8 = lVar7.f4367s;
                } else {
                    i8 = 0;
                }
                if (lVar6 != null) {
                    i10 = lVar6.f4367s;
                }
                int i13 = i10 - i8;
                if (i13 != 1 && (i13 != 0 || z5)) {
                    e(lVar2);
                    f(lVar);
                } else {
                    f(lVar);
                }
                if (z5) {
                    return;
                }
            } else if (i11 == 0) {
                lVar.f4367s = i6 + 1;
                if (z5) {
                    return;
                }
            } else {
                lVar.f4367s = Math.max(i6, i7) + 1;
                if (!z5) {
                    return;
                }
            }
            lVar = lVar.f4359k;
        }
    }

    public final void c(l lVar, boolean z5) {
        l lVar2;
        l lVar3;
        int i6;
        if (z5) {
            l lVar4 = lVar.f4363o;
            lVar4.f4362n = lVar.f4362n;
            lVar.f4362n.f4363o = lVar4;
        }
        l lVar5 = lVar.f4360l;
        l lVar6 = lVar.f4361m;
        l lVar7 = lVar.f4359k;
        int i7 = 0;
        if (lVar5 != null && lVar6 != null) {
            if (lVar5.f4367s > lVar6.f4367s) {
                l lVar8 = lVar5.f4361m;
                while (true) {
                    l lVar9 = lVar8;
                    lVar3 = lVar5;
                    lVar5 = lVar9;
                    if (lVar5 == null) {
                        break;
                    } else {
                        lVar8 = lVar5.f4361m;
                    }
                }
            } else {
                l lVar10 = lVar6.f4360l;
                while (true) {
                    lVar2 = lVar6;
                    lVar6 = lVar10;
                    if (lVar6 == null) {
                        break;
                    } else {
                        lVar10 = lVar6.f4360l;
                    }
                }
                lVar3 = lVar2;
            }
            c(lVar3, false);
            l lVar11 = lVar.f4360l;
            if (lVar11 != null) {
                i6 = lVar11.f4367s;
                lVar3.f4360l = lVar11;
                lVar11.f4359k = lVar3;
                lVar.f4360l = null;
            } else {
                i6 = 0;
            }
            l lVar12 = lVar.f4361m;
            if (lVar12 != null) {
                i7 = lVar12.f4367s;
                lVar3.f4361m = lVar12;
                lVar12.f4359k = lVar3;
                lVar.f4361m = null;
            }
            lVar3.f4367s = Math.max(i6, i7) + 1;
            d(lVar, lVar3);
            return;
        }
        if (lVar5 != null) {
            d(lVar, lVar5);
            lVar.f4360l = null;
        } else if (lVar6 != null) {
            d(lVar, lVar6);
            lVar.f4361m = null;
        } else {
            d(lVar, null);
        }
        b(lVar7, false);
        this.f4372n--;
        this.f4373o++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f4371m = null;
        this.f4372n = 0;
        this.f4373o++;
        l lVar = this.f4374p;
        lVar.f4363o = lVar;
        lVar.f4362n = lVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        l lVar = null;
        if (obj != null) {
            try {
                lVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (lVar == null) {
            return false;
        }
        return true;
    }

    public final void d(l lVar, l lVar2) {
        l lVar3 = lVar.f4359k;
        lVar.f4359k = null;
        if (lVar2 != null) {
            lVar2.f4359k = lVar3;
        }
        if (lVar3 != null) {
            if (lVar3.f4360l == lVar) {
                lVar3.f4360l = lVar2;
                return;
            } else {
                lVar3.f4361m = lVar2;
                return;
            }
        }
        this.f4371m = lVar2;
    }

    public final void e(l lVar) {
        int i6;
        int i7;
        l lVar2 = lVar.f4360l;
        l lVar3 = lVar.f4361m;
        l lVar4 = lVar3.f4360l;
        l lVar5 = lVar3.f4361m;
        lVar.f4361m = lVar4;
        if (lVar4 != null) {
            lVar4.f4359k = lVar;
        }
        d(lVar, lVar3);
        lVar3.f4360l = lVar;
        lVar.f4359k = lVar3;
        int i8 = 0;
        if (lVar2 != null) {
            i6 = lVar2.f4367s;
        } else {
            i6 = 0;
        }
        if (lVar4 != null) {
            i7 = lVar4.f4367s;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        lVar.f4367s = max;
        if (lVar5 != null) {
            i8 = lVar5.f4367s;
        }
        lVar3.f4367s = Math.max(max, i8) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        k kVar = this.f4375q;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(0, this);
        this.f4375q = kVar2;
        return kVar2;
    }

    public final void f(l lVar) {
        int i6;
        int i7;
        l lVar2 = lVar.f4360l;
        l lVar3 = lVar.f4361m;
        l lVar4 = lVar2.f4360l;
        l lVar5 = lVar2.f4361m;
        lVar.f4360l = lVar5;
        if (lVar5 != null) {
            lVar5.f4359k = lVar;
        }
        d(lVar, lVar2);
        lVar2.f4361m = lVar;
        lVar.f4359k = lVar2;
        int i8 = 0;
        if (lVar3 != null) {
            i6 = lVar3.f4367s;
        } else {
            i6 = 0;
        }
        if (lVar5 != null) {
            i7 = lVar5.f4367s;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        lVar.f4367s = max;
        if (lVar4 != null) {
            i8 = lVar4.f4367s;
        }
        lVar2.f4367s = Math.max(max, i8) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        l lVar;
        if (obj != null) {
            try {
                lVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (lVar != null) {
                return null;
            }
            return lVar.f4366r;
        }
        lVar = null;
        if (lVar != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        k kVar = this.f4376r;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(1, this);
        this.f4376r = kVar2;
        return kVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 == null && !this.f4370l) {
                throw new NullPointerException("value == null");
            }
            l a6 = a(obj, true);
            Object obj3 = a6.f4366r;
            a6.f4366r = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        l lVar;
        if (obj != null) {
            try {
                lVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (lVar != null) {
                c(lVar, true);
            }
            if (lVar != null) {
                return null;
            }
            return lVar.f4366r;
        }
        lVar = null;
        if (lVar != null) {
        }
        if (lVar != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4372n;
    }
}
