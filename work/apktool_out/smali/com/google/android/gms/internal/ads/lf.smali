.class public Lcom/google/android/gms/internal/ads/lf;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public final c:Lcom/google/android/gms/internal/ads/Iu;

.field public final d:Lcom/google/android/gms/internal/ads/Iu;

.field public final e:Lcom/google/android/gms/internal/ads/Iu;

.field public final f:Lcom/google/android/gms/internal/ads/Ze;

.field public g:Lcom/google/android/gms/internal/ads/Iu;

.field public h:I

.field public final i:Ljava/util/HashMap;

.field public final j:Ljava/util/HashSet;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->a:I

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->b:I

    sget-object v0, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 2
    sget-object v0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->c:Lcom/google/android/gms/internal/ads/Iu;

    .line 4
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->d:Lcom/google/android/gms/internal/ads/Iu;

    .line 5
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->e:Lcom/google/android/gms/internal/ads/Iu;

    .line 6
    sget-object v1, Lcom/google/android/gms/internal/ads/Ze;->a:Lcom/google/android/gms/internal/ads/Ze;

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/lf;->f:Lcom/google/android/gms/internal/ads/Ze;

    .line 7
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->g:Lcom/google/android/gms/internal/ads/Iu;

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->h:I

    new-instance v0, Ljava/util/HashMap;

    .line 8
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->i:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashSet;

    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->j:Ljava/util/HashSet;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/eG;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Lcom/google/android/gms/internal/ads/sf;->a:I

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->a:I

    iget v0, p1, Lcom/google/android/gms/internal/ads/sf;->b:I

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->b:I

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/sf;->c:Lcom/google/android/gms/internal/ads/Iu;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->c:Lcom/google/android/gms/internal/ads/Iu;

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/sf;->d:Lcom/google/android/gms/internal/ads/Iu;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->d:Lcom/google/android/gms/internal/ads/Iu;

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/sf;->e:Lcom/google/android/gms/internal/ads/Iu;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->e:Lcom/google/android/gms/internal/ads/Iu;

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/sf;->f:Lcom/google/android/gms/internal/ads/Ze;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->f:Lcom/google/android/gms/internal/ads/Ze;

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/sf;->g:Lcom/google/android/gms/internal/ads/Iu;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->g:Lcom/google/android/gms/internal/ads/Iu;

    iget v0, p1, Lcom/google/android/gms/internal/ads/sf;->h:I

    iput v0, p0, Lcom/google/android/gms/internal/ads/lf;->h:I

    new-instance v0, Ljava/util/HashSet;

    iget-object v1, p1, Lcom/google/android/gms/internal/ads/sf;->j:Lcom/google/android/gms/internal/ads/uu;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->j:Ljava/util/HashSet;

    new-instance v0, Ljava/util/HashMap;

    .line 11
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/sf;->i:Lcom/google/android/gms/internal/ads/Nu;

    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/lf;->i:Ljava/util/HashMap;

    return-void
.end method
