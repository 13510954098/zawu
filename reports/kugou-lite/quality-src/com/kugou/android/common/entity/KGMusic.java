package com.kugou.android.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.kugou.android.mymusic.personalfm.model.RecSongInfo;
import com.kugou.common.config.j0;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.player.queuelist.QueueInfoEntity;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.bbk.SongCoverFilter;
import com.kugou.framework.database.LocalMusicDao;
import com.kugou.framework.database.channel.entity.ChannelCommentHelper;
import com.kugou.framework.database.utils.MusicInfo;
import com.kugou.framework.musicfees.entity.MusicTransParamEnenty;
import com.kugou.framework.musicfees.entity.TransParamClassmap;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.statistics.easytrace.entity.SkSourceType;
import com.kugou.shortvideo.media.player.codec.MediaDecoder;
import com.tencent.kg.hippy.loader.modules.FileModule;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class KGMusic implements ISong, Parcelable, Serializable, Cloneable, MusicPkgFeeUtilsV3.MusicpackAdvance {
    public static final int CAN_DOWNLOAD_FALSE = 2;
    public static final int CAN_DOWNLOAD_TRUE = 1;
    public static final int CAN_DOWNLOAD_UNKNOWN = 0;
    public static final int MUSIC_DOWNLOADED = 1;
    public static final int MUSIC_DOWNLOADING = 2;
    public static final int MUSIC_DOWNLOAD_UNKNOWN = 0;
    public static final int MUSIC_NOT_DOWNLOAD = 3;
    public static final String MUSIC_SOURCE_CLOUD = "网络收藏";
    public static final String MUSIC_SOURCE_INNER_PAGE = "内嵌页";
    public static final int TYPE_SRC_LYC = 2;
    public static final int TYPE_SRC_MUSIC = 1;
    private static final long serialVersionUID = -5837004380001017968L;
    protected String accompanimentHash;
    protected int accompanimentId;
    protected long accompanimentTime;
    private String addUserIds;
    private AISongExt aiSongExt;
    private long aiSongId;
    protected long albumID;
    protected long albumMatchTime;
    protected String albumName;
    protected long artistID;
    protected String artistName;
    protected long audioId;
    private int audioIndex;
    private int audioType;
    private int audition;
    private int authorId;
    private String behavior;
    protected int bitrate;
    private String bpmType;
    private String brief;
    private int canPlay;
    private String channelCommentId;
    private int charge;
    private long classMapAttr0;
    private int collectLevelCount;
    private long collectTime;
    protected String curMark;
    protected String displayName;
    protected long duration;
    private String extParams;
    private String extname;
    private ExtraInfo extraInfo;
    private int failProcess;
    private long favLastUpdateTime;
    protected String feeAlbumId;
    protected int feeType;
    private int fileEncryptType;
    protected long fileId;
    private boolean fromLocalMusic;
    protected String fullName;
    private int genTing;
    protected String genre;
    protected int genreId;
    private int gif_id;
    private String globalCollectionId;
    private String guessYouLikeBiString;
    private int guessYouLikeMark;
    private String hallId;
    protected int has_accompany;
    protected String hash320;
    protected String hashHigh;
    protected int hashType;
    protected String hashValue;
    private String hashViperMastertape;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected long f64248id;
    private boolean ignoreAlubmBuyDialog;
    private String imgUrl;
    private int inList;
    private boolean initiativePlay;
    private long ipMapAttr0;
    private boolean isAutoCut;
    protected boolean isExclusivePublish;
    private boolean isFileDownloaded;
    private boolean isFromMyAsset;
    protected int isInsertPlay;
    private boolean isLocalEncryptUpgradeMP3;
    private boolean isMusicCloudFile;
    private boolean isPlayMusicCloud;
    private int isPublish;
    protected boolean isReset;
    private boolean isUserPlay;
    private boolean isUserSetLanguage;
    private boolean isUserSetPublishYear;
    protected int isnew;
    private String language;
    private long languageMatchTime;
    private long localMusicFeeId;
    protected String m4aHash;
    protected long m4aSize;
    protected String m4aUrl;
    private int mDownloadStatus;
    private int mFlag;
    private MusicCloudInfo mMusicCloudInfo;
    protected String mPlayListPicPath;
    private String mSpecialOrAlbumName;
    private int maskOfForceDownload;
    protected long mixId;
    private String module;
    int musicFeeStatus;
    private String musicFeeType;
    private String musicLinkExtInfo;
    public int musicLinkSource;
    protected int musicSource;
    private MusicTransParamEnenty musicTransParamEnenty;
    protected int musiclibId;
    protected String musicpath;
    protected String mvHashValue;
    protected long mvMatchTime;
    protected int mvTracks;
    protected int mvType;
    private int oldCpy;
    protected long oldMixId;
    private int payType;
    private long playCount;
    protected int playListCloudListId;
    protected int playListCreateListId;
    protected long playListCreateUserId;
    protected String playListCreateUserName;
    protected int playListId;
    protected String playListName;
    protected int playListSource;
    protected int playListType;
    private int postCount;
    private String publishDate;
    private String publishYear;
    private long publishYearMatchTime;
    private int quality;
    private int qualityFeeSource;
    private long qualityMap;
    private int rankId;
    private RecSongInfo recSongInfo;
    private RecentPlay recentPlayInfo;
    protected String remark;
    private int scid;
    protected long sid;
    private SingerInfo[] singerInfos;
    protected long size;
    protected long size320;
    protected long sizeHigh;
    private long sizeViperMastertape;

    /* JADX INFO: renamed from: sk, reason: collision with root package name */
    private String f64249sk;
    private int songSource;
    protected String songType;
    private int sort;
    protected String source;
    protected String sourceHash;
    private int sourceMode;
    protected String sourceType;
    private int specialId;
    protected String sqHash;
    protected long sqSize;
    protected int srctype;
    private int tag;
    private long tagGenre0;
    private HashSet<Integer> tagIdSet;
    private String topic;
    protected long trackID;
    protected String trackName;
    private int ugcReviewed;
    private long updateFeeStatusTime;
    public static final Parcelable.Creator<KGMusic> CREATOR = new a();
    private static final Pattern sDisplayNamePattern = Pattern.compile("\\(\\d+\\)\\s?$");

    class a implements Parcelable.Creator<KGMusic> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KGMusic createFromParcel(Parcel parcel) {
            if (SwordSwitches.switches8 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(parcel, this, 729182367758919L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (KGMusic) swordProxyResultProxy1Arg.result;
                }
            }
            return new KGMusic(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KGMusic[] newArray(int i11) {
            if (SwordSwitches.switches8 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 729186662726720L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (KGMusic[]) swordProxyResultProxy1Arg.result;
                }
            }
            return new KGMusic[i11];
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$kugou$common$entity$SongQuality;

        static {
            int[] iArr = new int[SongQuality.values().length];
            $SwitchMap$com$kugou$common$entity$SongQuality = iArr;
            try {
                iArr[SongQuality.QUALITY_VIPER_MASTERTAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_HIFI_HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_SUPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_HIGHEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_STANDARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_LOW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public KGMusic() {
        this.gif_id = -1;
        this.postCount = -1;
        this.playCount = 0L;
        this.ignoreAlubmBuyDialog = false;
        this.aiSongId = 0L;
        this.sid = -1L;
        this.f64248id = -1L;
        this.fileId = -1L;
        this.hashType = -100;
        this.feeType = -1;
        this.fullName = "";
        this.source = "未知来源";
        this.sourceType = "";
        this.genreId = -1;
        this.albumMatchTime = 0L;
        this.isInsertPlay = 0;
        this.sourceMode = -1;
        this.oldCpy = -1;
        this.mDownloadStatus = 0;
        this.audioType = 0;
        this.sort = 0;
        this.audioIndex = 0;
        this.fromLocalMusic = false;
        this.isUserPlay = false;
        this.initiativePlay = false;
        this.maskOfForceDownload = -1;
        this.guessYouLikeMark = -1;
        this.guessYouLikeBiString = "";
    }

    private void buildPart1(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727700604019782L).isSupported) {
            kGSong.setType(-1);
            kGSong.setHashValue(getHashValue());
            kGSong.setHashType(this.hashType);
            kGSong.setDisplayName(getDisplayName());
        }
    }

    private void buildPart10(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727661949313605L).isSupported) {
            kGSong.setTopic(getTopic());
            kGSong.setUgcReviewed(getUgcReviewed());
            kGSong.setQualityFeeSource(getQualityFeeSource());
            kGSong.setFailProcess(getFailProcess());
        }
    }

    private void buildPart11(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727657654346308L).isSupported) {
            kGSong.setPayType(getPayType());
            kGSong.setMusicFeeType(getMusicFeeType());
            kGSong.setUpdateFeeStatusTime(getUpdateFeeStatusTime());
            kGSong.setMaskOfForceDownload(getMaskOfForceDownload());
        }
    }

    private void buildPart12(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727653359379011L).isSupported) {
            kGSong.setOldCpy(getOldCpy());
            kGSong.setCurMark(getCurMark());
            kGSong.musicLinkSource = this.musicLinkSource;
            kGSong.setSingerInfos(getSingerInfos());
        }
    }

    private void buildPart13(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727649064411714L).isSupported) {
            kGSong.setMusicCloudInfo(getMusicCloudInfo());
            kGSong.setExtName(getExtname());
            kGSong.setSpecialId(getSpecialId());
            kGSong.setGlobalCollectionId(getGlobalCollectionId());
        }
    }

    private void buildPart14(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727644769444417L).isSupported) {
            kGSong.setmSpecialOrAlbumName(this.mSpecialOrAlbumName);
            kGSong.setGuessYouLikeMark(getGuessYouLikeMark());
            kGSong.setAudioType(getAudioType());
        }
    }

    private void buildPart15(KGSong kGSong) {
        if (SwordSwitches.switches8 != null) {
            boolean z11 = SwordProxy.proxy1Arg(kGSong, this, 727640474477120L).isSupported;
        }
    }

    private void buildPart16(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727636179509319L).isSupported) {
            kGSong.setSort(getSort());
            kGSong.setAudioIndex(getAudioIndex());
            kGSong.setIsFileDownloaded(isFileDownloaded());
            kGSong.setDownloaded(isDownloaded());
        }
    }

    private void buildPart17(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727631884542022L).isSupported) {
            kGSong.setRecSongInfo(getRecSongInfo());
            kGSong.applyExtraInfo(getExtraInfo());
            kGSong.setMusicTransParamEnenty(getMusicTransParamEnenty());
            kGSong.setGuessYouLikeBiString(getGuessYouLikeBiString());
        }
    }

    private void buildPart18(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727627589574725L).isSupported) {
            kGSong.setMusicSource(getMusicSource());
            kGSong.setSk(getSk());
            kGSong.setPlayMusicCloud(isPlayMusicCloud());
            kGSong.setMusicLinkExtInfo(getMusicLinkExtInfo());
        }
    }

    private void buildPart19(KGSong kGSong) {
        if (SwordSwitches.switches8 != null) {
            boolean z11 = SwordProxy.proxy1Arg(kGSong, this, 727623294607428L).isSupported;
        }
    }

    private void buildPart2(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727696309052485L).isSupported) {
            kGSong.setBitrate(getBitrate());
            kGSong.setDuration(getDuration());
            kGSong.setHash_320(getHash320());
            kGSong.setSqHash(getSqHash());
        }
    }

    private void buildPart20(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727618999640131L).isSupported) {
            kGSong.setHashHigh(getHashHigh());
            kGSong.setSizeHigh(getSizeHigh());
        }
    }

    private void buildPart21(KGSong kGSong) {
        if (SwordSwitches.switches8 != null) {
            boolean z11 = SwordProxy.proxy1Arg(kGSong, this, 727614704672834L).isSupported;
        }
    }

    private void buildPart22(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727610409705537L).isSupported) {
            kGSong.setImgUrl(getImgUrl());
        }
    }

    private void buildPart23(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727606114738240L).isSupported) {
            kGSong.setQualityMap(getQualityMap());
            kGSong.setHashViperMastertape(getHashViperMastertape());
            kGSong.setSizeViperMastertape(getSizeViperMastertape());
        }
    }

    private void buildPart24(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727601819770439L).isSupported) {
            kGSong.setInitiativePlay(isInitiativePlay());
        }
    }

    private void buildPart25(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727597524803142L).isSupported) {
            kGSong.setHas_accompany(getHas_accompany());
            kGSong.setRemark(getRemark());
            kGSong.setClassMapAttr0(getClassMapAttr0());
            kGSong.setIpMapAttr0(getIpMapAttr0());
        }
    }

    private void buildPart3(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727692014085188L).isSupported) {
            kGSong.setM4aHash(getM4aHash());
            kGSong.setSize(getSize());
            kGSong.setM4aSize((int) getM4aSize());
            kGSong.setSize_320((int) getSize320());
        }
    }

    private void buildPart4(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727687719117891L).isSupported) {
            kGSong.setSqSize((int) getSqSize());
            kGSong.setArtistName(getArtistName());
            kGSong.setBitrate(getBitrate());
            kGSong.setTrackName(getTrackName());
        }
    }

    private void buildPart5(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727683424150594L).isSupported) {
            kGSong.setMvHashValue(getMvHashValue());
        }
    }

    private void buildPart6(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727679129183297L).isSupported) {
            kGSong.setCharge(getCharge());
            kGSong.setSource(getSource());
            kGSong.setModule(getModule());
            kGSong.setSongSource(getSongSource());
        }
    }

    private void buildPart7(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727674834216000L).isSupported) {
            kGSong.setAccompanimentHash(getAccompanimentHash());
            kGSong.setAccompanimentTime(getAccompanimentTime());
            kGSong.setAccompanimentId(getAccompanimentId());
        }
    }

    private void buildPart8(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727670539248199L).isSupported) {
            kGSong.setFeeAlbumId(getFeeAlbumId());
            kGSong.setMixId(getMixId());
            kGSong.setAudioId(getAudioId());
            if (getAlbumID() > 0) {
                kGSong.setAlbumId((int) getAlbumID());
                kGSong.setAlbumName(getAlbumName());
            }
        }
    }

    private void buildPart9(KGSong kGSong) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(kGSong, this, 727666244280902L).isSupported) {
            kGSong.setId(getId());
            kGSong.setCurMark(getCurMark());
            kGSong.setSourceHash(getSourceHash());
            kGSong.setFileId((int) getFileId());
        }
    }

    public static KGMusic copyKGMusic(KGMusic kGMusic) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGMusic, null, 727825158073411L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGMusic) swordProxyResultProxy1Arg.result;
            }
        }
        if (kGMusic == null) {
            return null;
        }
        KGMusic kGMusic2 = new KGMusic();
        kGMusic2.setHas_accompany(kGMusic.has_accompany);
        kGMusic2.setAccompanimentHash(kGMusic.accompanimentHash);
        kGMusic2.setAccompanimentTime(kGMusic.accompanimentTime);
        kGMusic2.setAccompanimentId(kGMusic.accompanimentId);
        kGMusic2.setAlbumID(kGMusic.albumID);
        kGMusic2.setAlbumMatchTime(kGMusic.albumMatchTime);
        kGMusic2.setAlbumName(kGMusic.albumName);
        kGMusic2.setArtistID(kGMusic.artistID);
        kGMusic2.setArtistName(kGMusic.artistName);
        kGMusic2.setCharge(kGMusic.charge);
        kGMusic2.setBitrate(kGMusic.bitrate);
        kGMusic2.setDisplayName(kGMusic.displayName);
        kGMusic2.setDuration(kGMusic.duration);
        kGMusic2.setFeeType(kGMusic.feeType);
        kGMusic2.setFullName(kGMusic.fullName);
        kGMusic2.setGenre(kGMusic.genre);
        kGMusic2.setGenreId(kGMusic.genreId);
        kGMusic2.setHash320(kGMusic.hash320);
        kGMusic2.setHashType(kGMusic.hashType);
        kGMusic2.setHashValue(kGMusic.hashValue);
        kGMusic2.setImgUrl(kGMusic.imgUrl);
        kGMusic2.setExclusivePublish(kGMusic.isExclusivePublish);
        kGMusic2.setIsInsertPlay(kGMusic.isInsertPlay());
        kGMusic2.setIsnew(kGMusic.isnew);
        kGMusic2.setM4aHash(kGMusic.m4aHash);
        kGMusic2.setM4aSize(kGMusic.m4aSize);
        kGMusic2.setM4aUrl(kGMusic.m4aUrl);
        kGMusic2.setMusicpath(kGMusic.musicpath);
        kGMusic2.setMvHashValue(kGMusic.mvHashValue);
        kGMusic2.setMvMatchTime(kGMusic.mvMatchTime);
        kGMusic2.setMvTracks(kGMusic.mvTracks);
        kGMusic2.setMvType(kGMusic.mvType);
        kGMusic2.setSid(kGMusic.sid);
        kGMusic2.setSize(kGMusic.size);
        kGMusic2.setSize320(kGMusic.size320);
        kGMusic2.setSource(kGMusic.source);
        kGMusic2.setSourceType(kGMusic.sourceType);
        kGMusic2.setSqHash(kGMusic.sqHash);
        kGMusic2.setSqSize(kGMusic.sqSize);
        kGMusic2.setSrctype(kGMusic.srctype);
        kGMusic2.setSongSource(kGMusic.getSongSource());
        kGMusic2.setTrackID(kGMusic.trackID);
        kGMusic2.setTrackName(kGMusic.trackName);
        kGMusic2.setChannelCommentId(kGMusic.getChannelCommentId());
        kGMusic2.setFeeAlbumId(kGMusic.feeAlbumId);
        kGMusic2.setMixId(kGMusic.mixId);
        kGMusic2.setAudioId(kGMusic.audioId);
        kGMusic2.setId(kGMusic.f64248id);
        kGMusic2.setCurMark(kGMusic.curMark);
        kGMusic2.setRemark(kGMusic.remark);
        kGMusic2.setTopic(kGMusic.topic);
        kGMusic2.setUgcReviewed(kGMusic.ugcReviewed);
        kGMusic2.setQualityFeeSource(kGMusic.qualityFeeSource);
        kGMusic2.setPlayListId(kGMusic.getPlayListId());
        kGMusic2.setPlayListCreateListId(kGMusic.getPlayListCreateListId());
        kGMusic2.setPlayListType(kGMusic.getPlayListType());
        kGMusic2.setPlayListName(kGMusic.getPlayListName());
        kGMusic2.setPlayListCreateUserId(kGMusic.getPlayListCreateUserId());
        kGMusic2.setPlayListCloudListId(kGMusic.getPlayListCloudListId());
        kGMusic2.setPlayListSource(kGMusic.getPlayListSource());
        kGMusic2.musicLinkSource = kGMusic.musicLinkSource;
        kGMusic2.setMusicCloudInfo(kGMusic.getMusicCloudInfo());
        kGMusic2.setExtname(kGMusic.extname);
        kGMusic2.setmSpecialOrAlbumName(kGMusic.getmSpecialOrAlbumName());
        kGMusic2.setAudioType(kGMusic.getAudioType());
        kGMusic2.setSort(kGMusic.getSort());
        kGMusic2.setAudioIndex(kGMusic.getAudioIndex());
        kGMusic2.setPublishYear(kGMusic.getPublishYear());
        kGMusic2.setPublishYearMatchTime(kGMusic.getPublishYearMatchTime());
        kGMusic2.setLanguage(kGMusic.getLanguage());
        kGMusic2.setLanguageMatchTime(kGMusic.getLanguageMatchTime());
        kGMusic2.setUserSetLanguage(kGMusic.isUserSetLanguage());
        kGMusic2.setUserSetPublishYear(kGMusic.isUserSetPublishYear());
        kGMusic2.setReset(kGMusic.isReset);
        kGMusic2.setMusicTransParamEnenty(kGMusic.getMusicTransParamEnenty());
        kGMusic2.setMusicSource(kGMusic.getMusicSource());
        kGMusic2.setSk(kGMusic.getSk());
        kGMusic2.setOldMixId(kGMusic.getOldMixId());
        kGMusic2.setPlayMusicCloud(kGMusic.isPlayMusicCloud());
        kGMusic2.setMusicLinkExtInfo(kGMusic.getMusicLinkExtInfo());
        kGMusic2.setExtParams(kGMusic.getExtParams());
        kGMusic2.setHashHigh(kGMusic.getHashHigh());
        kGMusic2.setSizeHigh(kGMusic.getSizeHigh());
        kGMusic2.setQualityMap(kGMusic.getQualityMap());
        kGMusic2.setHashViperMastertape(kGMusic.getHashViperMastertape());
        kGMusic2.setSizeViperMastertape(kGMusic.getSizeViperMastertape());
        kGMusic2.setClassMapAttr0(kGMusic.getClassMapAttr0());
        kGMusic2.setIpMapAttr0(kGMusic.getIpMapAttr0());
        kGMusic2.postCount = kGMusic.getPostCount();
        kGMusic2.playCount = kGMusic.getPlayCount();
        return kGMusic2;
    }

    public static KGMusic createFromJson(JSONObject jSONObject) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(jSONObject, null, 727816568138817L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGMusic) swordProxyResultProxy1Arg.result;
            }
        }
        KGMusic kGMusic = new KGMusic();
        kGMusic.setHas_accompany(jSONObject.optInt("has_accompany", 0));
        kGMusic.setAccompanimentHash(jSONObject.optString("accompanimentHash"));
        kGMusic.setAccompanimentTime(jSONObject.optLong("accompanimentTime"));
        kGMusic.setAccompanimentId(jSONObject.optInt("accompanimentId", 0));
        kGMusic.setAlbumID(jSONObject.optLong("albumID", -1L));
        kGMusic.setAlbumMatchTime(jSONObject.optLong("albumMatchTime", -1L));
        kGMusic.setAlbumName(jSONObject.optString("albumName"));
        kGMusic.setArtistID(jSONObject.optLong("artistID", -1L));
        kGMusic.setArtistName(jSONObject.optString("artistName"));
        kGMusic.setPlayCount(jSONObject.optInt("play_count"));
        kGMusic.setBitrate(jSONObject.optInt(MediaFormat.KEY_BIT_RATE));
        kGMusic.setCharge(jSONObject.optInt("charge"));
        kGMusic.setDisplayName(jSONObject.optString("displayName"));
        kGMusic.setDuration(jSONObject.optLong("duration", -1L));
        kGMusic.setFeeType(jSONObject.optInt("feeType"));
        kGMusic.setFullName(jSONObject.optString("fullName"));
        kGMusic.setGenre(jSONObject.optString("genre"));
        kGMusic.setGenreId(jSONObject.optInt("genreId"));
        kGMusic.setHash320(jSONObject.optString("hash320"));
        kGMusic.setHashType(jSONObject.optInt("hashType"));
        kGMusic.setHashValue(jSONObject.optString("hashValue"));
        kGMusic.setImgUrl(jSONObject.optString("imgUrl"));
        kGMusic.setExclusivePublish(jSONObject.optBoolean("isExclusivePublish"));
        kGMusic.setIsInsertPlay(jSONObject.optBoolean("isInsertPlay"));
        kGMusic.setIsnew(jSONObject.optInt("isnew"));
        kGMusic.setM4aHash(jSONObject.optString("m4aHash"));
        kGMusic.setM4aSize(jSONObject.optLong("m4aSize", -1L));
        kGMusic.setM4aUrl(jSONObject.optString("m4aUrl"));
        kGMusic.setMusicpath(jSONObject.optString("musicpath"));
        kGMusic.setMvHashValue(jSONObject.optString("mvHashValue"));
        kGMusic.setMvMatchTime(jSONObject.optLong("mvMatchTime", -1L));
        kGMusic.setMvTracks(jSONObject.optInt("mvTracks"));
        kGMusic.setMvType(jSONObject.optInt("mvType"));
        kGMusic.setSid(jSONObject.optLong(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, -1L));
        kGMusic.setSize(jSONObject.optLong("size", -1L));
        kGMusic.setSize320(jSONObject.optLong("size320", -1L));
        kGMusic.setSource(jSONObject.optString("source"));
        kGMusic.setSourceType(jSONObject.optString("sourceType"));
        kGMusic.setSongSource(jSONObject.optInt("songSource"));
        kGMusic.setSourceHash(jSONObject.optString("sourceHash"));
        kGMusic.setSqHash(jSONObject.optString("sqHash"));
        kGMusic.setSqSize(jSONObject.optLong("sqSize", -1L));
        kGMusic.setSrctype(jSONObject.optInt("srctype"));
        kGMusic.setTrackID(jSONObject.optLong("trackID"));
        kGMusic.setTrackName(jSONObject.optString("trackName"));
        kGMusic.setFeeAlbumId(jSONObject.optString("feeAlbumId"));
        kGMusic.setChannelCommentId(jSONObject.optString("channelCommentId"));
        kGMusic.setHallId(jSONObject.optString(QueueInfoEntity.HALL_ID));
        kGMusic.setMixId(jSONObject.optLong("mixId"));
        kGMusic.setAudioId(jSONObject.optLong("audioId"));
        kGMusic.setAuthorId(jSONObject.optInt("authorId"));
        kGMusic.setSpecialId(jSONObject.optInt("specialId"));
        kGMusic.setGlobalCollectionId(jSONObject.optString("globalCollectionId"));
        kGMusic.setRankId(jSONObject.optInt("rankId"));
        kGMusic.setId(jSONObject.optLong("id", -1L));
        kGMusic.setCurMark(jSONObject.optString("curMark"));
        kGMusic.setCurMark(jSONObject.optString("remark"));
        kGMusic.setTopic(jSONObject.optString("topic"));
        kGMusic.setUgcReviewed(jSONObject.optInt("ugcReviewed"));
        kGMusic.setQualityFeeSource(jSONObject.optInt("qualityFeeSource"));
        kGMusic.setSongSource(jSONObject.optInt("songSource"));
        kGMusic.setFailProcess(jSONObject.optInt("failProcess"));
        kGMusic.setPayType(jSONObject.optInt("payType"));
        kGMusic.setMusicFeeType(jSONObject.optString("musicFeeType"));
        kGMusic.setUpdateFeeStatusTime(jSONObject.optLong("updateFeeStatusTime"));
        kGMusic.setMaskOfForceDownload(jSONObject.optInt("maskOfForceDownload", -1));
        kGMusic.setOldCpy(jSONObject.optInt("oldCpy", -1));
        kGMusic.setCurMark(jSONObject.optString("curMark"));
        kGMusic.setPlayListId(jSONObject.optInt("playListId"));
        kGMusic.setPlayListCreateListId(jSONObject.optInt("playListCreateListId"));
        kGMusic.setPlayListType(jSONObject.optInt("playListType"));
        kGMusic.setPlayListName(jSONObject.optString("playListName"));
        kGMusic.setPlayListCreateUserId(jSONObject.optLong("playListCreateUserId"));
        kGMusic.setPlayListCloudListId(jSONObject.optInt("playListCloudListId"));
        kGMusic.setPlayListSource(jSONObject.optInt("playListSource"));
        kGMusic.musicLinkSource = jSONObject.optInt("musicLinkSource");
        kGMusic.setMusiclibId(jSONObject.optInt("musiclibId"));
        kGMusic.setPlayListCreateUserName(jSONObject.optString("playListCreateUserName"));
        kGMusic.setPlayListPicPath(jSONObject.optString("mPlayListPicPath"));
        kGMusic.setmSpecialOrAlbumName(jSONObject.optString("mSpecialOrAlbumName"));
        kGMusic.setPublishYear(jSONObject.optString("publishYear", ""));
        kGMusic.setPublishYearMatchTime(jSONObject.optLong("publishYearMatchTime", 0L));
        kGMusic.setUserSetPublishYear(jSONObject.optBoolean("isUserSetPublishYear", false));
        kGMusic.setLanguage(jSONObject.optString("language", ""));
        kGMusic.setLanguageMatchTime(jSONObject.optLong("languageMatchTime", 0L));
        kGMusic.setUserSetLanguage(jSONObject.optBoolean("isUserSetLanguage", false));
        kGMusic.setReset(jSONObject.optBoolean("isReset", false));
        kGMusic.setSk(jSONObject.optString("sk", SkSourceType.DEFAULT_UNKNOW));
        kGMusic.setExtParams(jSONObject.optString("ext_params"));
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("singer_info");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                SingerInfo[] singerInfoArr = new SingerInfo[jSONArrayOptJSONArray.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    SingerInfo singerInfo = new SingerInfo();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    singerInfo.setSingerId(jSONObject2.optInt("id"));
                    singerInfo.setSingerName(jSONObject2.optString("name"));
                    singerInfoArr[i11] = singerInfo;
                }
                kGMusic.setSingerInfos(singerInfoArr);
            }
        } catch (JSONException e11) {
            a2.l0(e11);
        }
        MusicCloudInfo musicCloudInfo = new MusicCloudInfo();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mMusicCloudInfo");
        if (jSONObjectOptJSONObject != null) {
            musicCloudInfo.n(jSONObjectOptJSONObject.optLong("mixId"));
            musicCloudInfo.k(jSONObjectOptJSONObject.optString("fileHash"));
            musicCloudInfo.i(jSONObjectOptJSONObject.optLong("audio_id"));
            musicCloudInfo.l(jSONObjectOptJSONObject.optLong("fileLength"));
            musicCloudInfo.o(jSONObjectOptJSONObject.optInt("qualityType"));
            musicCloudInfo.j(jSONObjectOptJSONObject.optString("cloudExtName"));
            musicCloudInfo.m(jSONObjectOptJSONObject.optString(FileModule.FileName));
            kGMusic.setMusicCloudInfo(musicCloudInfo);
        }
        kGMusic.setExtname(jSONObject.optString("extName"));
        kGMusic.setGuessYouLikeMark(jSONObject.optInt("guessYouLikeMark", -1));
        kGMusic.setAudioType(jSONObject.optInt("audioType", 0));
        kGMusic.setSort(jSONObject.optInt("sort", 0));
        kGMusic.setAudioIndex(jSONObject.optInt("audioIndex", 0));
        kGMusic.setRecSongInfo(RecSongInfo.parseRecSongInfo(jSONObject.optJSONObject("recSongInfo")));
        kGMusic.applyExtraInfo(ExtraInfo.fromJsonObj(jSONObject.optJSONObject("extraInfo")));
        kGMusic.setGuessYouLikeBiString(jSONObject.optString("guessYouLikeBiString"));
        kGMusic.setPlayMusicCloud(jSONObject.optBoolean("isPlayMusicCloud"));
        MusicTransParamEnenty.jsonToEnenty(jSONObject, kGMusic);
        kGMusic.setMusicSource(jSONObject.optInt("musicSource", 0));
        kGMusic.setOldMixId(jSONObject.optLong("oldMixId", 0L));
        kGMusic.setMusicLinkExtInfo(jSONObject.optString("musicLinkExtInfo"));
        kGMusic.setAISongId(jSONObject.optLong("ai_song_id"));
        kGMusic.setAISongExt(AISongExt.a(jSONObject.optJSONObject("ai_song_ext")));
        kGMusic.setHashHigh(jSONObject.optString("hashHigh"));
        kGMusic.setSizeHigh(jSONObject.optLong("sizeHigh"));
        kGMusic.setQualityMap(jSONObject.optLong("qualityMap"));
        kGMusic.setHashViperMastertape(jSONObject.optString("hashViperMastertape"));
        kGMusic.setSizeViperMastertape(jSONObject.optLong("sizeViperMastertape"));
        kGMusic.setClassMapAttr0(jSONObject.optLong("classMapAttr0", 0L));
        kGMusic.setIpMapAttr0(jSONObject.optLong("ipMapAttr0", 0L));
        kGMusic.setPostCount(jSONObject.optInt("post_count", -1));
        return kGMusic;
    }

    public static KGMusic fromKgSong(KGSong kGSong) {
        LocalMusic localMusic = null;
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGSong, null, 727722078856771L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGMusic) swordProxyResultProxy1Arg.result;
            }
        }
        if (kGSong == null) {
            return null;
        }
        if (TextUtils.isEmpty(kGSong.getHashValue()) && kGSong.getId() > 0) {
            LocalMusic localMusicM = LocalMusicDao.M(kGSong.getId());
            KGFile kGFileT = com.kugou.common.filemanager.service.util.b.T(kGSong.getId());
            if (kGFileT != null && localMusicM != null && !TextUtils.isEmpty(kGFileT.Z()) && !TextUtils.isEmpty(kGSong.getFilePath()) && kGFileT.Z().equalsIgnoreCase(kGSong.getFilePath())) {
                localMusicM.setFile(kGFileT);
                if (TextUtils.isEmpty(localMusicM.getSongType())) {
                    localMusicM.setSongType(kGSong.getSongType());
                }
                localMusicM.setSourceHash(kGSong.getSourceHash());
                localMusic = localMusicM;
            }
        }
        if (localMusic == null) {
            return kGSong.toMusic();
        }
        localMusic.setMixId(kGSong.getMixId());
        localMusic.setAudioId(kGSong.getAudioId());
        localMusic.setMusicCloudInfo(kGSong.getMusicCloudInfo());
        localMusic.setFailProcess(kGSong.getFailProcess());
        localMusic.setPayType(kGSong.getPayType());
        localMusic.setMusicFeeType(kGSong.getMusicFeeType());
        localMusic.setUpdateFeeStatusTime(kGSong.getUpdateFeeStatusTime());
        localMusic.setOldCpy(kGSong.getOldCpy());
        localMusic.setAudioType(kGSong.getAudioType());
        localMusic.setSort(kGSong.getSort());
        localMusic.setAudioIndex(kGSong.getAudioIndex());
        localMusic.setMusicTransParamEnenty(kGSong.getMusicTransParamEnenty());
        localMusic.musicLinkSource = kGSong.musicLinkSource;
        localMusic.setmSpecialOrAlbumName(kGSong.getmSpecialOrAlbumName());
        localMusic.setMusicSource(kGSong.getMusicSource());
        localMusic.setPlayMusicCloud(kGSong.isPlayMusicCloud());
        return localMusic;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    public static List<KGMusic> fromKgSongs(List<KGSong> list) {
        LocalMusic localMusicM;
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, null, 727717783889474L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (List) swordProxyResultProxy1Arg.result;
            }
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            KGSong kGSong = list.get(i11);
            if (!TextUtils.isEmpty(kGSong.getHashValue()) || kGSong.getId() <= 0) {
                localMusicM = null;
            } else {
                localMusicM = LocalMusicDao.M(kGSong.getId());
                KGFile kGFileT = com.kugou.common.filemanager.service.util.b.T(kGSong.getId());
                if (kGFileT == null || localMusicM == null || TextUtils.isEmpty(kGFileT.Z()) || TextUtils.isEmpty(kGSong.getFilePath()) || !kGFileT.Z().equalsIgnoreCase(kGSong.getFilePath())) {
                    localMusicM = null;
                } else {
                    localMusicM.setFile(kGFileT);
                    if (TextUtils.isEmpty(localMusicM.getSongType())) {
                        localMusicM.setSongType(kGSong.getSongType());
                    }
                    localMusicM.setSourceHash(kGSong.getSourceHash());
                }
            }
            if (localMusicM != null) {
                localMusicM.setMixId(kGSong.getMixId());
                localMusicM.setAudioId(kGSong.getAudioId());
                localMusicM.setMusicCloudInfo(kGSong.getMusicCloudInfo());
                localMusicM.setFailProcess(kGSong.getFailProcess());
                localMusicM.setPayType(kGSong.getPayType());
                localMusicM.setMusicFeeType(kGSong.getMusicFeeType());
                localMusicM.setUpdateFeeStatusTime(kGSong.getUpdateFeeStatusTime());
                localMusicM.setOldCpy(kGSong.getOldCpy());
                localMusicM.setAudioType(kGSong.getAudioType());
                localMusicM.setSort(kGSong.getSort());
                localMusicM.setAudioIndex(kGSong.getAudioIndex());
                localMusicM.setMusicTransParamEnenty(kGSong.getMusicTransParamEnenty());
                localMusicM.musicLinkSource = kGSong.musicLinkSource;
                localMusicM.setmSpecialOrAlbumName(kGSong.getmSpecialOrAlbumName());
                localMusicM.setMusicSource(kGSong.getMusicSource());
                localMusicM.setPlayMusicCloud(kGSong.isPlayMusicCloud());
                arrayList.add(localMusicM);
            } else {
                arrayList.add(kGSong.toMusic());
            }
        }
        return arrayList;
    }

    public static boolean isMusicDisplayNameTheSame(String str, String str2) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(str, str2, null, 727726373824068L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Pattern pattern = sDisplayNamePattern;
            Matcher matcher = pattern.matcher(str);
            Matcher matcher2 = pattern.matcher(str2);
            String strReplaceAll = matcher.replaceAll("");
            String strReplaceAll2 = matcher2.replaceAll("");
            if (!TextUtils.isEmpty(strReplaceAll) && !TextUtils.isEmpty(strReplaceAll2) && strReplaceAll.equals(strReplaceAll2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMusicWithSameHash(KGMusic kGMusic, KGMusic kGMusic2) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(kGMusic, kGMusic2, null, 727571754999360L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (kGMusic == null || kGMusic2 == null) {
            return false;
        }
        return kGMusic.isHashOfThisMusic(kGMusic2.getHashValue()) || kGMusic.isHashOfThisMusic(kGMusic2.getHash320()) || kGMusic.isHashOfThisMusic(kGMusic2.getSqHash());
    }

    public static String makeAiFileKey(String str, long j11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(str, Long.valueOf(j11), null, 727554575129668L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (String) swordProxyResultProxy2Arg.result;
            }
        }
        return str + VLConstants.PROPERTY_KEY_DATA_DIVIDER + j11 + "-ai";
    }

    public static String makeAiToneFileKey(String str, long j11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(str, Long.valueOf(j11), null, 727558870096965L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (String) swordProxyResultProxy2Arg.result;
            }
        }
        return str + VLConstants.PROPERTY_KEY_DATA_DIVIDER + j11;
    }

    public static String makeDownFileKey(String str, String str2, SongQuality songQuality, long j11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(str, str2, songQuality, Long.valueOf(j11), null, 727541690227777L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return (String) swordProxyResultProxy4Arg.result;
            }
        }
        if (!j0.e0() || !"ogg".equals(str)) {
            return makeFileKey(str2, songQuality, j11);
        }
        return str2 + VLConstants.PROPERTY_KEY_DATA_DIVIDER + songQuality.getType() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + String.valueOf(j11) + "-down";
    }

    public static String makeForceFileKey(String str) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 727550280162371L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return str + "-force";
    }

    public static String makeInMemoryFileKey(String str) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 727563165064262L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return str + "-memoryonly";
    }

    public static String makeListenFileKey(String str) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 727545985195074L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return str + "-pary";
    }

    private boolean shouldKeepClassmapAttr0(MusicTransParamEnenty musicTransParamEnenty, MusicTransParamEnenty musicTransParamEnenty2) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(musicTransParamEnenty, musicTransParamEnenty2, this, 726867380352068L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return musicTransParamEnenty != null && musicTransParamEnenty2 != null && musicTransParamEnenty2.isFromCache() && musicTransParamEnenty.getClassmap() != null && musicTransParamEnenty.getClassmap().f113846b > 0 && (musicTransParamEnenty2.getClassmap() == null || musicTransParamEnenty2.getClassmap().f113846b <= 0);
    }

    private boolean shouldKeepIpmapAttr0(MusicTransParamEnenty musicTransParamEnenty, MusicTransParamEnenty musicTransParamEnenty2) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(musicTransParamEnenty, musicTransParamEnenty2, this, 726863085384771L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return musicTransParamEnenty != null && musicTransParamEnenty2 != null && musicTransParamEnenty2.isFromCache() && musicTransParamEnenty.getIpmapAttr0() > 0 && musicTransParamEnenty2.getIpmapAttr0() <= 0;
    }

    @Deprecated
    public static KGSong[] toKgSongArray(KGMusic[] kGMusicArr) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGMusicArr, null, 727704898987079L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGSong[]) swordProxyResultProxy1Arg.result;
            }
        }
        int length = kGMusicArr.length;
        KGSong[] kGSongArr = new KGSong[length];
        for (int i11 = 0; i11 < length; i11++) {
            kGSongArr[i11] = kGMusicArr[i11].buildKgSong();
        }
        return kGSongArr;
    }

    public static List<KGMusic> transforFromKGSongs(List<KGSong> list) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, null, 727713488922177L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (List) swordProxyResultProxy1Arg.result;
            }
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(list.get(i11).toMusic());
        }
        return arrayList;
    }

    public String allSizeToString() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727305467022914L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return "size=" + this.size + ", m4aSize=" + this.m4aSize + ", size320=" + this.size320 + ", sqSize=" + this.sqSize + ", sizeViperMastertape=" + this.sizeViperMastertape;
    }

    public void applyExtraInfo(ExtraInfo extraInfo) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(extraInfo, this, 727923942322754L).isSupported) {
            ExtraInfo extraInfo2 = this.extraInfo;
            if (extraInfo2 == null) {
                this.extraInfo = extraInfo;
            } else {
                extraInfo2.apply(extraInfo);
            }
        }
    }

    public void applyStanderMusicCharge(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727752143628354L).isSupported) {
            this.charge = i11 | this.charge;
        }
    }

    @Deprecated
    public KGSong buildKgSong() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727593229835845L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGSong) swordProxyResultProxy0Arg.result;
            }
        }
        KGSong kGSong = new KGSong("unknown");
        buildPart1(kGSong);
        buildPart2(kGSong);
        buildPart3(kGSong);
        buildPart4(kGSong);
        buildPart5(kGSong);
        buildPart6(kGSong);
        buildPart7(kGSong);
        buildPart8(kGSong);
        buildPart9(kGSong);
        buildPart10(kGSong);
        buildPart11(kGSong);
        buildPart12(kGSong);
        buildPart13(kGSong);
        buildPart14(kGSong);
        buildPart15(kGSong);
        buildPart16(kGSong);
        buildPart17(kGSong);
        buildPart18(kGSong);
        buildPart19(kGSong);
        buildPart20(kGSong);
        buildPart21(kGSong);
        buildPart22(kGSong);
        buildPart23(kGSong);
        buildPart24(kGSong);
        buildPart25(kGSong);
        return kGSong;
    }

    public MusicInfo buildMusicInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727936827224645L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (MusicInfo) swordProxyResultProxy0Arg.result;
            }
        }
        MusicInfo musicInfo = new MusicInfo();
        musicInfo.setHashValue(getHashValue());
        musicInfo.setMixId(getMixId());
        return musicInfo;
    }

    public Object clone() throws CloneNotSupportedException {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727838042975302L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return swordProxyResultProxy0Arg.result;
            }
        }
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        if (SwordSwitches.switches8 == null) {
            return 0;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727490150619205L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Integer) swordProxyResultProxy0Arg.result).intValue();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KGMusic)) {
            return false;
        }
        KGMusic kGMusic = (KGMusic) obj;
        if (this.aiSongId > 0 && kGMusic.aiSongId > 0) {
            return getAISongId() == kGMusic.aiSongId;
        }
        if (this.mixId > 0 && kGMusic.getMixId() > 0) {
            return this.mixId == kGMusic.getMixId();
        }
        if (this.mixId > 0 || kGMusic.getMixId() > 0) {
            return false;
        }
        if (TextUtils.isEmpty(this.hashValue) || TextUtils.isEmpty(kGMusic.getHashValue()) || TextUtils.isEmpty(this.displayName)) {
            return (this.sid == -1 || kGMusic.getSid() == -1 || this.sid != kGMusic.getSid()) ? false : true;
        }
        return this.hashValue.equalsIgnoreCase(kGMusic.getHashValue()) && this.displayName.equals(kGMusic.getDisplayName());
    }

    @Nullable
    public AISongExt getAISongExt() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727129373361217L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (AISongExt) swordProxyResultProxy0Arg.result;
            }
        }
        return this.aiSongExt;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getAISongId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727120783426119L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.aiSongId;
    }

    public String getAccompanimentHash() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727773618464839L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.accompanimentHash;
    }

    public int getAccompanimentId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727799388269125L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.accompanimentId;
    }

    public long getAccompanimentTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727790798334531L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.accompanimentTime;
    }

    public String getAddUserIds() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727984071865920L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.addUserIds;
    }

    public long getAlbumID() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727077833752645L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.albumID;
    }

    @Override // com.kugou.android.common.entity.ISong
    public int getAlbumId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727069243818051L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return (int) this.albumID;
    }

    public long getAlbumMatchTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727198092838977L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.albumMatchTime;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getAlbumName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727064948850754L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.albumName;
    }

    public long getArtistID() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727206682773571L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.artistID;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getArtistName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727163733100097L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if (!TextUtils.isEmpty(this.displayName) && ("未知歌手".equals(this.artistName) || TextUtils.isEmpty(this.artistName))) {
            int iIndexOf = this.displayName.indexOf(" - ");
            if (iIndexOf == -1) {
                iIndexOf = this.displayName.indexOf(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
            }
            if (iIndexOf > 0) {
                this.artistName = this.displayName.substring(0, iIndexOf).trim();
            }
        }
        if (TextUtils.isEmpty(this.artistName)) {
            this.artistName = "未知歌手";
        }
        return this.artistName;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getAudioId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727116488458822L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.audioId;
    }

    public int getAudioIndex() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726828725645891L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.audioIndex;
    }

    @Override // com.kugou.android.common.entity.ISong
    public int getAudioType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726811545776199L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.audioType;
    }

    public int getAudition() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726476538322497L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.audition;
    }

    public int getAuthorId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726914624992839L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.authorId;
    }

    public String getBehavior() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727756438595651L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.behavior;
    }

    public int getBitrate() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727271107284034L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.bitrate;
    }

    public String getBpmType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726399228909639L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.bpmType;
    }

    public String getBrief() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727928237290051L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.brief;
    }

    public int getCanPlay() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727966891996228L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.canPlay;
    }

    public String getChannelCommentId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726442178583617L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.channelCommentId;
        return str == null ? "" : str;
    }

    public int getCharge() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727739258725959L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.charge;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getClassMapAttr0() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726613977278017L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        long j11 = this.classMapAttr0;
        if (j11 != 0) {
            return j11;
        }
        MusicTransParamEnenty musicTransParamEnenty = getMusicTransParamEnenty();
        if (musicTransParamEnenty != null && musicTransParamEnenty.getClassmap() != null) {
            this.classMapAttr0 = musicTransParamEnenty.getClassmap().f113846b;
        }
        return this.classMapAttr0;
    }

    public int getCollectLevelCount() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726407818844737L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.collectLevelCount;
    }

    public long getCollectTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726416408779331L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.collectTime;
    }

    public String getCurMark() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726966164601411L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.curMark;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getDisplayName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726974754536005L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.displayName;
    }

    public String getDisplayNameReverse() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726979049503302L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String artistName = getArtistName();
        String trackName = getTrackName();
        if (!TextUtils.isEmpty(artistName) && !TextUtils.isEmpty(trackName)) {
            return String.format("%s - %s", trackName, artistName);
        }
        if (TextUtils.isEmpty(artistName) || !TextUtils.isEmpty(trackName)) {
            return (!TextUtils.isEmpty(artistName) || TextUtils.isEmpty(trackName)) ? "" : trackName;
        }
        return artistName;
    }

    public int getDownloadStatus() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726734236363845L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mDownloadStatus;
    }

    public long getDuration() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727279697218628L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.duration;
    }

    public String getExtParams() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726463653420102L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.extParams;
    }

    public String getExtname() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726785775972417L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.extname;
    }

    public ExtraInfo getExtraInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727919647355457L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (ExtraInfo) swordProxyResultProxy0Arg.result;
            }
        }
        return this.extraInfo;
    }

    public int getFailProcess() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726760006168131L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.failProcess;
    }

    public long getFavLastUpdateTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726382049040451L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.favLastUpdateTime;
    }

    public String getFeeAlbumId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727086423687239L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.feeAlbumId;
    }

    public long getFeeAlbumIdSafe() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727090718655040L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return com.kugou.fanxing.core.common.utils.i.e(this.feeAlbumId, 0);
    }

    public String getFeeStatusKey() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727030589111874L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return t90.b.f(this.hashValue, getFeeAlbumId());
    }

    public int getFeeType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727395661337159L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.feeType;
    }

    public int getFileEncryptType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726880265253959L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.fileEncryptType;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getFileId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726996229372994L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.fileId;
    }

    public long getFileSizeByQuality(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 728009841669702L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Long) swordProxyResultProxy1Arg.result).longValue();
            }
        }
        switch (b.$SwitchMap$com$kugou$common$entity$SongQuality[songQuality.ordinal()]) {
            case 1:
                if (hasViperMasterTape()) {
                    return getSizeViperMastertape();
                }
            case 2:
                if (!TextUtils.isEmpty(getHashHigh()) || z.c(getQualityMap())) {
                    return getSizeHigh();
                }
            case 3:
                if (!TextUtils.isEmpty(getSqHash())) {
                    return getSqSize();
                }
            case 4:
                if (!TextUtils.isEmpty(getHash320())) {
                    return getSize320();
                }
            case 5:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return getSize();
                }
            case 6:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return getM4aSize();
                }
            default:
                return 0L;
        }
    }

    public int getFlag() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726837315580485L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mFlag;
    }

    public String getFullName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727412841206851L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.fullName;
    }

    public int getGenTing() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727975481930822L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.genTing;
    }

    public String getGenre() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727180912969285L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.genre;
    }

    public int getGenreId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727189502903879L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.genreId;
    }

    public int getGif_id() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726467948387399L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.gif_id;
    }

    public String getGlobalCollectionId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726536667865159L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.globalCollectionId;
    }

    public String getGuessYouLikeBiString() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727893877551171L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.guessYouLikeBiString;
    }

    public int getGuessYouLikeMark() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727902467485765L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.guessYouLikeMark;
    }

    public String getHallId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726450768518211L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.hallId;
    }

    public String getHasPintTrackName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727056358916160L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if (TextUtils.isEmpty(this.fullName)) {
            return this.trackName;
        }
        int iIndexOf = this.fullName.indexOf(" - ");
        int i11 = iIndexOf + 3;
        if (iIndexOf == -1) {
            iIndexOf = this.fullName.indexOf(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
            i11 = iIndexOf + 1;
        }
        if (iIndexOf <= 0) {
            return this.fullName;
        }
        String str = this.fullName;
        return str.substring(i11, str.length()).trim();
    }

    public int getHas_accompany() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727812273171520L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.has_accompany;
    }

    public String getHash320() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727318351924805L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.hash320;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public String getHashHigh() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726579617539137L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.hashHigh;
    }

    public int getHashType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727232452577857L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        if (!TextUtils.isEmpty(this.hash320) || !TextUtils.isEmpty(this.sqHash)) {
            this.hashType = 300;
        }
        int i11 = this.hashType;
        if ((i11 == 1 || i11 == 0) && a2.f106038e) {
            a2.m("BLUE", "HashType error, hash type is of old hash type: " + this.hashType);
        }
        return this.hashType;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getHashValue() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727223862642759L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.hashValue;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public String getHashViperMastertape() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726596797408325L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.hashViperMastertape;
    }

    public long getId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726957574666817L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.f64248id;
    }

    public int getIfCanDownload() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727241042512451L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int hashType = getHashType();
        if (hashType > 0 || this.mixId > 0) {
            return 1;
        }
        return m.a(hashType) ? 2 : 0;
    }

    public String getImgUrl() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727481560684611L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return SongCoverFilter.c().filter(Long.valueOf(this.mixId)).booleanValue() ? VLConstants.PROPERTY_KEY_DATA_DIVIDER : this.imgUrl;
    }

    public int getInList() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726845905515079L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.inList;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getIpMapAttr0() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726622567212611L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        long j11 = this.ipMapAttr0;
        if (j11 != 0) {
            return j11;
        }
        MusicTransParamEnenty musicTransParamEnenty = getMusicTransParamEnenty();
        if (musicTransParamEnenty != null && musicTransParamEnenty.getIpmapAttr0() > 0) {
            this.ipMapAttr0 = musicTransParamEnenty.getIpmapAttr0();
        }
        return this.ipMapAttr0;
    }

    public boolean getIsMusicCloud() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727150848197702L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        MusicCloudInfo musicCloudInfo = this.mMusicCloudInfo;
        if (musicCloudInfo != null) {
            return !TextUtils.isEmpty(musicCloudInfo.d());
        }
        return false;
    }

    public int getIsPublish() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727576049966657L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.isPublish;
    }

    public int getIsnew() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727404251272257L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.isnew;
    }

    public String getKey() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727498740553799L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return !TextUtils.isEmpty(this.hashValue) ? getHashValue() : this.musicpath;
    }

    public String getLanguage() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726682696755777L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.language;
    }

    public long getLanguageMatchTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726686991723074L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.languageMatchTime;
    }

    public long getLocalMusicFeeId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726794365907011L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.localMusicFeeId;
    }

    public String getM4aHash() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727288287153222L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.m4aHash;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public long getM4aSize() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727296877088320L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.m4aSize;
    }

    public String getM4aUrl() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727309761990211L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.m4aUrl;
    }

    public int getMaskOfForceDownload() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726897445123651L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.maskOfForceDownload;
    }

    @Override // com.kugou.android.common.entity.ISong
    public long getMixId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727107898524228L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return (!getIsMusicCloud() || getMusicCloudInfo().getMixId() <= 0) ? this.mixId : getMusicCloudInfo().getMixId();
    }

    public String getModule() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727765028530245L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.module;
    }

    public MusicCloudInfo getMusicCloudInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727885287616577L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (MusicCloudInfo) swordProxyResultProxy0Arg.result;
            }
        }
        return this.mMusicCloudInfo;
    }

    public int getMusicFeeStatus() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726888855189057L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.musicFeeStatus;
    }

    public String getMusicFeeType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726751416233537L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.musicFeeType;
    }

    public String getMusicLinkExtInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727949712127040L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.musicLinkExtInfo;
    }

    @Override // com.kugou.android.common.entity.ISong
    public int getMusicLinkSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727253927414342L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.musicLinkSource;
    }

    public int getMusicSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726699876624965L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.musicSource;
    }

    @Override // com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3.MusicpackAdvance
    public MusicTransParamEnenty getMusicTransParamEnenty() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726854495450177L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (MusicTransParamEnenty) swordProxyResultProxy0Arg.result;
            }
        }
        return this.musicTransParamEnenty;
    }

    public int getMusiclibId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726493718191685L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.musiclibId;
    }

    public String getMusicpath() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727262517349440L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.musicpath;
    }

    public String getMvHashValue() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727352711663685L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.mvHashValue;
    }

    public long getMvMatchTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727378481467971L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.mvMatchTime;
    }

    public int getMvTracks() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727361301598279L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mvTracks;
    }

    public int getMvType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727369891533377L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mvType;
    }

    public SongQuality getNearestSongQuality(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 727511625456194L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy1Arg.result;
            }
        }
        switch (b.$SwitchMap$com$kugou$common$entity$SongQuality[songQuality.ordinal()]) {
            case 1:
                return (!da0.m.i() || (TextUtils.isEmpty(getHashViperMastertape()) && !z.f(this.qualityMap))) ? getNearestSongQuality(SongQuality.QUALITY_HIFI_HIGH) : SongQuality.QUALITY_VIPER_MASTERTAPE;
            case 2:
                if (hasHifiQuality()) {
                    return SongQuality.QUALITY_HIFI_HIGH;
                }
            case 3:
                if (!TextUtils.isEmpty(getSqHash())) {
                    return SongQuality.QUALITY_SUPER;
                }
            case 4:
                if (!TextUtils.isEmpty(getHash320())) {
                    return SongQuality.QUALITY_HIGHEST;
                }
            case 5:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return SongQuality.QUALITY_STANDARD;
                }
            case 6:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return SongQuality.QUALITY_LOW;
                }
            default:
                return SongQuality.QUALITY_NONE;
        }
    }

    public String getNearestSongQualityHash(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 727515920423491L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        switch (b.$SwitchMap$com$kugou$common$entity$SongQuality[songQuality.ordinal()]) {
            case 1:
                return (da0.m.i() && z.f(this.qualityMap) && !TextUtils.isEmpty(getHashViperMastertape())) ? getHashViperMastertape() : getNearestSongQualityHash(SongQuality.QUALITY_HIFI_HIGH);
            case 2:
                if (hasHifiQuality()) {
                    return getHashHigh();
                }
            case 3:
                if (!TextUtils.isEmpty(getSqHash())) {
                    return getSqHash();
                }
            case 4:
                if (!TextUtils.isEmpty(getHash320())) {
                    return getHash320();
                }
            case 5:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return getHashValue();
                }
            case 6:
                if (!TextUtils.isEmpty(getHashValue())) {
                    return getHashValue();
                }
            default:
                return getHashValue();
        }
    }

    public int getOldCpy() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726802955841605L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.oldCpy;
    }

    public long getOldMixId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727034884079171L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.oldMixId;
    }

    public int getPayType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726768596102725L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.payType;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getPdid() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727099308589634L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return ChannelCommentHelper.INSTANCE.getPdid(this.channelCommentId);
    }

    public long getPlayCount() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726429293681222L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        RecentPlay recentPlay = this.recentPlayInfo;
        if (recentPlay != null) {
            recentPlay.getmPlayCount();
        }
        return this.playCount;
    }

    public int getPlayListCloudListId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726502308126279L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.playListCloudListId;
    }

    public int getPlayListCreateListId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726545257800257L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.playListCreateListId;
    }

    public long getPlayListCreateUserId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726571027604039L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.playListCreateUserId;
    }

    public String getPlayListCreateUserName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726485128257091L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.playListCreateUserName;
    }

    public int getPlayListId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726519487995971L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.playListId;
    }

    public String getPlayListName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726528077930565L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.playListName;
    }

    public int getPlayListSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726510898061377L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.playListSource;
    }

    public int getPlayListType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726562437669445L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.playListType;
    }

    @Override // com.kugou.android.common.entity.ISong
    public int getPostCount() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726437883616320L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.postCount;
    }

    public String getPublishDate() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727584639901251L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.publishDate;
    }

    public String getPublishYear() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726674106820679L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.publishYear;
    }

    public long getPublishYearMatchTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726678401788480L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.publishYearMatchTime;
    }

    public int getQuality() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 728001251735108L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.quality;
    }

    public int getQualityFeeSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727013409242182L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.qualityFeeSource;
    }

    public long getQualityMap() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727958302061634L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.qualityMap;
    }

    public int getRankId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726931804862531L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.rankId;
    }

    public String getRawArtistName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727047768981062L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.artistName;
    }

    public String getRawTrackName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727043474013765L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.trackName;
    }

    public String getRealHashValue() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727228157610560L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.hashValue;
        return str == null ? "" : str;
    }

    public RecSongInfo getRecSongInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727911057420359L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (RecSongInfo) swordProxyResultProxy0Arg.result;
            }
        }
        return this.recSongInfo;
    }

    public RecentPlay getRecentPlayInfo() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727996956767811L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (RecentPlay) swordProxyResultProxy0Arg.result;
            }
        }
        return this.recentPlayInfo;
    }

    public String getRemark() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727451495913028L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.remark;
    }

    public int getScid() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727438611011137L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.scid;
    }

    public long getSid() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726948984731719L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.sid;
    }

    public SingerInfo[] getSingerInfos() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727876697681479L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SingerInfo[]) swordProxyResultProxy0Arg.result;
            }
        }
        return this.singerInfos;
    }

    public long getSize() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727215272708165L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.size;
    }

    public long getSize320() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727326941859399L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.size320;
    }

    public long getSizeHigh() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726588207473731L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.sizeHigh;
    }

    public long getSizeViperMastertape() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726605387342919L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.sizeViperMastertape;
    }

    public String getSk() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727142258263108L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f64249sk;
    }

    public int getSongSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726940394797125L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.songSource;
    }

    public String getSongType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727842337942599L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.songType;
    }

    public int getSort() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726820135711297L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.sort;
    }

    public String getSource() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727421431141445L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.source;
    }

    public String getSourceHash() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726987639438400L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.sourceHash;
    }

    public int getSourceMode() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727833748008005L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.sourceMode;
    }

    public String getSourceType() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727447200945731L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if (TextUtils.isEmpty(this.sourceType)) {
            this.sourceType = "";
        }
        return this.sourceType;
    }

    public int getSpecialId() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726923214927937L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.specialId;
    }

    public String getSqHash() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727335531794497L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        String str = this.sqHash;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public long getSqSize() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727344121729091L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.sqSize;
    }

    public int getSrctype() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727464380814919L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.srctype;
    }

    public int getTag() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726712761527360L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.tag;
    }

    public long getTagGenre0() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726390638975045L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.tagGenre0;
    }

    @Override // com.kugou.android.common.entity.ISong
    public HashSet<Integer> getTagIdSet() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726635452114502L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (HashSet) swordProxyResultProxy0Arg.result;
            }
        }
        return this.tagIdSet;
    }

    public String getTopic() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727168028067394L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.topic;
    }

    public long getTrackID() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727155143164999L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.trackID;
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getTrackName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727052063948359L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if (!TextUtils.isEmpty(this.trackName) || TextUtils.isEmpty(this.displayName)) {
            return this.trackName;
        }
        int iIndexOf = this.displayName.indexOf(" - ");
        int i11 = iIndexOf + 3;
        if (iIndexOf == -1) {
            iIndexOf = this.displayName.indexOf(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
            i11 = iIndexOf + 1;
        }
        if (iIndexOf <= 0) {
            return this.displayName;
        }
        String str = this.displayName;
        return str.substring(i11, str.length()).trim();
    }

    @Override // com.kugou.android.common.entity.ISong
    public String getTzid() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727103603556931L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return ChannelCommentHelper.INSTANCE.getTzid(this.channelCommentId);
    }

    public int getUgcReviewed() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727004819307588L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.ugcReviewed;
    }

    public long getUpdateFeeStatusTime() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726777186037319L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.updateFeeStatusTime;
    }

    public String getmPlayListPicPath() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727872402714182L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.mPlayListPicPath;
    }

    public String getmSpecialOrAlbumName() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727430021076039L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.mSpecialOrAlbumName;
    }

    public boolean hasHifiQuality() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727503035521600L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (da0.m.g()) {
            return !TextUtils.isEmpty(getHashHigh()) || z.c(this.qualityMap);
        }
        return false;
    }

    public boolean hasOrtherQuelityHash() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727245337479748L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return (TextUtils.isEmpty(this.hash320) && TextUtils.isEmpty(this.sqHash)) ? false : true;
    }

    public boolean hasViperMasterTape() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727528805325382L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return da0.m.i() && (!TextUtils.isEmpty(getHashViperMastertape()) || z.f(getQualityMap()));
    }

    public int hashCode() {
        int i11;
        int i12 = 629;
        if (TextUtils.isEmpty(this.hashValue) || TextUtils.isEmpty(this.displayName)) {
            long j11 = this.sid;
            if (j11 == -1) {
                return super.hashCode();
            }
            i11 = (int) ((j11 >>> 32) ^ j11);
        } else {
            String str = this.displayName;
            int iHashCode = 629 + (str == null ? 0 : str.hashCode());
            String str2 = this.hashValue;
            int iHashCode2 = (iHashCode * 37) + (str2 != null ? str2.toLowerCase().hashCode() : 0);
            long j12 = this.mixId;
            i11 = (int) ((j12 >>> 32) ^ j12);
            i12 = iHashCode2 * 37;
        }
        return i12 + i11;
    }

    public boolean isAutoCut() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727782208399937L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isAutoCut;
    }

    public boolean isDownloaded() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726742826298439L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.mDownloadStatus == 1;
    }

    public boolean isDownloading() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726747121266240L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.mDownloadStatus == 2;
    }

    public boolean isExclusivePublish() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727387071402565L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isExclusivePublish;
    }

    public boolean isFileDownloaded() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726717056494657L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isFileDownloaded;
    }

    public boolean isFromLocalMusic() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726871675319365L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.fromLocalMusic;
    }

    public boolean isFromMyAsset() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727017704209479L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isFromMyAsset;
    }

    public boolean isHashOfThisMusic(String str) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 727567460031559L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(getHashValue()) || str.equalsIgnoreCase(getHash320()) || str.equalsIgnoreCase(getSqHash()) || str.equalsIgnoreCase(getM4aHash());
    }

    public boolean isIgnoreAlubmBuyDialog() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726553847734851L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.ignoreAlubmBuyDialog;
    }

    public boolean isInitiativePlay() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727850927877697L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.initiativePlay;
    }

    public boolean isInsertPlay() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727472970750017L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isInsertPlay == 1;
    }

    public boolean isLocalEncryptUpgradeMP3() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726906035058245L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isLocalEncryptUpgradeMP3;
    }

    public boolean isMusicCloudFile() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726725646429251L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isMusicCloudFile;
    }

    public boolean isPlayMusicCloud() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727941122191942L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isPlayMusicCloud;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e A[RETURN] */
    public boolean isQualityExist(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 727507330488897L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        switch (b.$SwitchMap$com$kugou$common$entity$SongQuality[songQuality.ordinal()]) {
            case 1:
                if (!TextUtils.isEmpty(getHashViperMastertape()) || z.f(this.qualityMap)) {
                    return true;
                }
                return false;
            case 2:
                if (hasHifiQuality()) {
                    return true;
                }
                return false;
            case 3:
                if (TextUtils.isEmpty(getSqHash())) {
                    return false;
                }
                return true;
            case 4:
                if (TextUtils.isEmpty(getHash320())) {
                    return false;
                }
                return true;
            case 5:
                if (TextUtils.isEmpty(getHashValue())) {
                    return false;
                }
                return true;
            case 6:
                if (TextUtils.isEmpty(getHashValue())) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public boolean isReset() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726665516886085L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isReset;
    }

    public boolean isTargetTag(int i11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727734963758662L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        HashSet<Integer> hashSet = this.tagIdSet;
        return hashSet != null && hashSet.contains(Integer.valueOf(i11));
    }

    public boolean isUserPlay() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727859517812291L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isUserPlay;
    }

    public boolean isUserSetLanguage() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726691286690371L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isUserSetLanguage;
    }

    public boolean isUserSetPublishYear() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 726695581657668L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.isUserSetPublishYear;
    }

    public String makeFileKey(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 727533100292679L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return makeFileKey(getHashValue(), songQuality, getMixId());
    }

    public void setAISongExt(AISongExt aISongExt) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(aISongExt, this, 727133668328514L).isSupported) {
            this.aiSongExt = aISongExt;
        }
    }

    public void setAISongId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727125078393920L).isSupported) {
            this.aiSongId = j11;
        }
    }

    public void setAccompanimentHash(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727777913432640L).isSupported) {
            this.accompanimentHash = str;
        }
    }

    public void setAccompanimentId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727803683236422L).isSupported) {
            this.accompanimentId = i11;
        }
    }

    public void setAccompanimentTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727795093301828L).isSupported) {
            this.accompanimentTime = j11;
        }
    }

    public void setAddUserIds(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727988366833217L).isSupported) {
            this.addUserIds = str;
        }
    }

    public void setAlbumID(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727082128719942L).isSupported) {
            this.albumID = j11;
        }
    }

    public void setAlbumMatchTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727202387806274L).isSupported) {
            this.albumMatchTime = j11;
        }
    }

    public void setAlbumName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727073538785348L).isSupported) {
            this.albumName = str;
        }
    }

    public void setArtistID(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727210977740868L).isSupported) {
            this.artistID = j11;
        }
    }

    public void setArtistName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727176618001988L).isSupported) {
            this.artistName = str;
        }
    }

    public void setAudioId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727137963295811L).isSupported) {
            if (j11 > 0 || this.isReset) {
                this.audioId = j11;
            }
        }
    }

    public void setAudioIndex(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726833020613188L).isSupported) {
            this.audioIndex = i11;
        }
    }

    public void setAudioType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726815840744000L).isSupported) {
            this.audioType = i11;
        }
    }

    public void setAudition(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726480833289794L).isSupported) {
            this.audition = i11;
        }
    }

    public void setAuthorId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726918919960640L).isSupported) {
            this.authorId = i11;
        }
    }

    public void setAutoCut(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727786503367234L).isSupported) {
            this.isAutoCut = z11;
        }
    }

    public void setBehavior(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727760733562948L).isSupported) {
            this.behavior = str;
        }
    }

    public void setBitrate(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727275402251331L).isSupported) {
            this.bitrate = i11;
        }
    }

    public void setBpmType(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726403523877440L).isSupported) {
            this.bpmType = str;
        }
    }

    public void setBrief(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727932532257348L).isSupported) {
            this.brief = str;
        }
    }

    public void setCanPlay(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727971186963525L).isSupported) {
            this.canPlay = i11;
        }
    }

    public void setChannelCommentId(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726446473550914L).isSupported) {
            this.channelCommentId = str;
        }
    }

    public void setCharge(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727743553693760L).isSupported) {
            this.charge = i11;
        }
    }

    public void setClassMapAttr0(@IntRange(from = MediaDecoder.PTS_NONE, to = MediaDecoder.PTS_EOS) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726618272245314L).isSupported) {
            this.classMapAttr0 = j11;
        }
    }

    public void setCollectLevelCount(@IntRange(from = -2147483648L) int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726412113812034L).isSupported) {
            this.collectLevelCount = i11;
        }
    }

    public void setCollectTime(@IntRange(from = 0) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726420703746628L).isSupported) {
            this.collectTime = j11;
        }
    }

    public void setCurMark(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726970459568708L).isSupported) {
            this.curMark = str;
        }
    }

    public void setDisplayName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726983344470599L).isSupported) {
            this.displayName = str;
        }
    }

    public void setDownloadStatus(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726738531331142L).isSupported) {
            this.mDownloadStatus = i11;
        }
    }

    public void setDuration(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727283992185925L).isSupported) {
            this.duration = j11;
            if (getM4aSize() <= 0) {
                setM4aSize(((((int) j11) / 1000) * 32000) / 8);
            }
        }
    }

    public void setExclusivePublish(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727391366369862L).isSupported) {
            this.isExclusivePublish = z11;
        }
    }

    public void setExtParams(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726459358452805L).isSupported) {
            this.extParams = str;
        }
    }

    public void setExtname(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726790070939714L).isSupported) {
            this.extname = str;
        }
    }

    public void setFailProcess(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726764301135428L).isSupported) {
            this.failProcess = i11;
        }
    }

    public void setFavLastUpdateTime(@IntRange(from = MediaDecoder.PTS_NONE, to = MediaDecoder.PTS_EOS) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726386344007748L).isSupported) {
            this.favLastUpdateTime = j11;
        }
    }

    public void setFeeAlbumId(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727095013622337L).isSupported) {
            this.feeAlbumId = str;
        }
    }

    public void setFeeType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727399956304960L).isSupported) {
            this.feeType = i11;
        }
    }

    public void setFileDownloaded(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726721351461954L).isSupported) {
            this.isFileDownloaded = z11;
        }
    }

    public void setFileEncryptType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726884560221760L).isSupported) {
            this.fileEncryptType = i11;
        }
    }

    public void setFileId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727000524340291L).isSupported) {
            this.fileId = j11;
        }
    }

    public void setFlag(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726841610547782L).isSupported) {
            this.mFlag = i11;
        }
    }

    public void setFromLocalMusic(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726875970286662L).isSupported) {
            this.fromLocalMusic = z11;
        }
    }

    public void setFromMyAsset(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727021999177280L).isSupported) {
            this.isFromMyAsset = z11;
        }
    }

    public void setFullName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727417136174148L).isSupported) {
            this.fullName = str;
        }
    }

    public void setGenTing(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727979776898119L).isSupported) {
            this.genTing = i11;
        }
    }

    public void setGenre(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727185207936582L).isSupported) {
            this.genre = str;
        }
    }

    public void setGenreId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727193797871680L).isSupported) {
            this.genreId = i11;
        }
    }

    public void setGif_id(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726472243355200L).isSupported) {
            this.gif_id = i11;
        }
    }

    public void setGlobalCollectionId(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726540962832960L).isSupported) {
            this.globalCollectionId = str;
        }
    }

    public void setGuessYouLikeBiString(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727898172518468L).isSupported) {
            this.guessYouLikeBiString = str;
        }
    }

    public void setGuessYouLikeMark(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727906762453062L).isSupported) {
            this.guessYouLikeMark = i11;
        }
    }

    public void setHallId(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726455063485508L).isSupported) {
            this.hallId = str;
        }
    }

    public void setHas_accompany(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727807978203719L).isSupported) {
            this.has_accompany = i11;
        }
    }

    public void setHash320(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727322646892102L).isSupported) {
            this.hash320 = str;
        }
    }

    public void setHashHigh(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726583912506434L).isSupported) {
            this.hashHigh = str;
        }
    }

    public void setHashType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727236747545154L).isSupported) {
            if (i11 == 1) {
                i11 = 100;
            } else if (i11 == 0) {
                i11 = -100;
            }
            this.hashType = i11;
        }
    }

    public void setHashValue(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727249632447045L).isSupported) {
            this.hashValue = str;
        }
    }

    public void setHashViperMastertape(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726601092375622L).isSupported) {
            this.hashViperMastertape = str;
        }
    }

    public void setId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726961869634114L).isSupported) {
            this.f64248id = j11;
        }
    }

    public void setIgnoreAlubmBuyDialog(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726558142702148L).isSupported) {
            this.ignoreAlubmBuyDialog = z11;
        }
    }

    public void setImgUrl(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727485855651908L).isSupported) {
            this.imgUrl = str;
        }
    }

    public void setInList(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726850200482880L).isSupported) {
            this.inList = i11;
        }
    }

    public void setInitiativePlay(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727855222844994L).isSupported) {
            this.initiativePlay = z11;
        }
    }

    public void setIpMapAttr0(@IntRange(from = MediaDecoder.PTS_NONE, to = MediaDecoder.PTS_EOS) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726626862179908L).isSupported) {
            this.ipMapAttr0 = j11;
        }
    }

    public void setIsInsertPlay(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727477265717314L).isSupported) {
            if (z11) {
                this.isInsertPlay = 1;
            } else {
                this.isInsertPlay = 0;
            }
        }
    }

    public void setIsLocalEncryptUpgradeMP3(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726910330025542L).isSupported) {
            this.isLocalEncryptUpgradeMP3 = z11;
        }
    }

    public void setIsPublish(@IntRange(from = -2147483648L, to = 2147483647L) int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727580344933954L).isSupported) {
            this.isPublish = i11;
        }
    }

    public void setIsnew(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727408546239554L).isSupported) {
            this.isnew = i11;
        }
    }

    public void setLanguage(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726648337016897L).isSupported) {
            this.language = str;
        }
    }

    public void setLanguageMatchTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726652631984194L).isSupported) {
            this.languageMatchTime = j11;
        }
    }

    public void setLocalMusicFeeId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726798660874308L).isSupported) {
            this.localMusicFeeId = j11;
        }
    }

    public void setM4aHash(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727292582120519L).isSupported) {
            this.m4aHash = SystemUtils.u6(str);
        }
    }

    public void setM4aSize(long j11) {
        if ((SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727301172055617L).isSupported) && j11 > 0) {
            this.m4aSize = j11;
        }
    }

    public void setM4aUrl(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727314056957508L).isSupported) {
            this.m4aUrl = str;
        }
    }

    public void setMaskOfForceDownload(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726901740090948L).isSupported) {
            this.maskOfForceDownload = i11;
        }
    }

    public void setMixId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727112193491525L).isSupported) {
            if (j11 > 0 || this.isReset) {
                this.mixId = j11;
            }
        }
    }

    public void setModule(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727769323497542L).isSupported) {
            this.module = str;
        }
    }

    public void setMusicCharge(int i11, int i12, int i13) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy3Arg(Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), this, 727747848661057L).isSupported) {
            this.charge = i11 + (i12 << 4) + (i13 << 8);
        }
    }

    public void setMusicCloudFile(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726729941396548L).isSupported) {
            this.isMusicCloudFile = z11;
        }
    }

    public void setMusicCloudInfo(MusicCloudInfo musicCloudInfo) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(musicCloudInfo, this, 727889582583874L).isSupported) {
            this.mMusicCloudInfo = musicCloudInfo;
        }
    }

    public void setMusicFeeStatus(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726893150156354L).isSupported) {
            this.musicFeeStatus = i11;
        }
    }

    public void setMusicFeeType(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726755711200834L).isSupported) {
            this.musicFeeType = str;
        }
    }

    public void setMusicLinkExtInfo(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727954007094337L).isSupported) {
            this.musicLinkExtInfo = str;
        }
    }

    public void setMusicLinkSource(@IntRange(from = 0) int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727258222381639L).isSupported) {
            this.musicLinkSource = i11;
        }
    }

    public void setMusicSource(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726704171592262L).isSupported) {
            this.musicSource = i11;
        }
    }

    @Override // com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3.MusicpackAdvance
    public void setMusicTransParamEnenty(MusicTransParamEnenty musicTransParamEnenty) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(musicTransParamEnenty, this, 726858790417474L).isSupported) {
            if (shouldKeepIpmapAttr0(this.musicTransParamEnenty, musicTransParamEnenty)) {
                musicTransParamEnenty.setIpmapAttr0(this.musicTransParamEnenty.getIpmapAttr0());
            }
            if (shouldKeepClassmapAttr0(this.musicTransParamEnenty, musicTransParamEnenty)) {
                TransParamClassmap transParamClassmap = new TransParamClassmap();
                transParamClassmap.f113846b = this.musicTransParamEnenty.getClassmap().f113846b;
                musicTransParamEnenty.setClassmap(transParamClassmap);
            }
            MusicTransParamEnenty musicTransParamEnenty2 = this.musicTransParamEnenty;
            if (musicTransParamEnenty2 != null && musicTransParamEnenty2.isFromCache() && musicTransParamEnenty != null) {
                musicTransParamEnenty.setFromCache(true);
            }
            this.musicTransParamEnenty = musicTransParamEnenty;
            if (musicTransParamEnenty == null || musicTransParamEnenty.isFromCache()) {
                return;
            }
            setQualityMap(this.musicTransParamEnenty.getQualityMapField());
        }
    }

    public void setMusiclibId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726498013158982L).isSupported) {
            this.musiclibId = i11;
        }
    }

    public void setMusicpath(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727266812316737L).isSupported) {
            this.musicpath = str;
        }
    }

    public void setMvHashValue(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727357006630982L).isSupported) {
            this.mvHashValue = str;
        }
    }

    public void setMvMatchTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727382776435268L).isSupported) {
            this.mvMatchTime = j11;
        }
    }

    public void setMvTracks(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727365596566080L).isSupported) {
            this.mvTracks = i11;
        }
    }

    public void setMvType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727374186500674L).isSupported) {
            this.mvType = i11;
        }
    }

    public void setOldCpy(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726807250808902L).isSupported) {
            this.oldCpy = i11;
        }
    }

    public void setOldMixId(long j11) {
        if ((SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727039179046468L).isSupported) && j11 > 0) {
            this.oldMixId = j11;
        }
    }

    public void setPayType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726772891070022L).isSupported) {
            this.payType = i11;
        }
    }

    public void setPlayCount(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726424998713925L).isSupported) {
            this.playCount = j11;
        }
    }

    public void setPlayListCloudListId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726506603094080L).isSupported) {
            this.playListCloudListId = i11;
        }
    }

    public void setPlayListCreateListId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726549552767554L).isSupported) {
            this.playListCreateListId = i11;
        }
    }

    public void setPlayListCreateUserId(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726575322571840L).isSupported) {
            this.playListCreateUserId = j11;
        }
    }

    public void setPlayListCreateUserName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726489423224388L).isSupported) {
            this.playListCreateUserName = str;
        }
    }

    public void setPlayListId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726523782963268L).isSupported) {
            this.playListId = i11;
        }
    }

    public void setPlayListName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726532372897862L).isSupported) {
            this.playListName = str;
        }
    }

    public void setPlayListPicPath(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727868107746885L).isSupported) {
            this.mPlayListPicPath = str;
        }
    }

    public void setPlayListSource(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726515193028674L).isSupported) {
            this.playListSource = i11;
        }
    }

    public void setPlayListType(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726566732636742L).isSupported) {
            this.playListType = i11;
        }
    }

    public void setPlayMusicCloud(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727945417159239L).isSupported) {
            this.isPlayMusicCloud = z11;
        }
    }

    @Override // com.kugou.android.common.entity.ISong
    public void setPostCount(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726433588648519L).isSupported) {
            this.postCount = i11;
        }
    }

    public void setPublishDate(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727588934868548L).isSupported) {
            this.publishDate = str;
        }
    }

    public void setPublishYear(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726639747081799L).isSupported) {
            this.publishYear = str;
        }
    }

    public void setPublishYearMatchTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726644042049600L).isSupported) {
            this.publishYearMatchTime = j11;
        }
    }

    public void setQuality(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 728005546702405L).isSupported) {
            this.quality = i11;
        }
    }

    public void setQualityFeeSource(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727026294144577L).isSupported) {
            this.qualityFeeSource = i11;
        }
    }

    public void setQualityMap(@IntRange(from = MediaDecoder.PTS_NONE) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727962597028931L).isSupported) {
            this.qualityMap = j11;
        }
    }

    public void setRankId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726936099829828L).isSupported) {
            this.rankId = i11;
        }
    }

    public void setRecSongInfo(RecSongInfo recSongInfo) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(recSongInfo, this, 727915352388160L).isSupported) {
            this.recSongInfo = recSongInfo;
        }
    }

    public void setRecentPlayInfo(RecentPlay recentPlay) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(recentPlay, this, 727992661800514L).isSupported) {
            this.recentPlayInfo = recentPlay;
        }
    }

    public void setRemark(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727455790880325L).isSupported) {
            this.remark = str;
        }
    }

    public void setReset(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726669811853382L).isSupported) {
            this.isReset = z11;
        }
    }

    public void setScid(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727442905978434L).isSupported) {
            this.scid = i11;
        }
    }

    public void setSid(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726953279699520L).isSupported) {
            this.sid = j11;
        }
    }

    public void setSingerInfos(SingerInfo[] singerInfoArr) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(singerInfoArr, this, 727880992649280L).isSupported) {
            this.singerInfos = singerInfoArr;
        }
    }

    public void setSize(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727219567675462L).isSupported) {
            this.size = j11;
        }
    }

    public void setSize320(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727331236827200L).isSupported) {
            this.size320 = j11;
        }
    }

    public void setSizeHigh(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726592502441028L).isSupported) {
            this.sizeHigh = j11;
        }
    }

    public void setSizeViperMastertape(@IntRange(from = -2147483648L) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726609682310720L).isSupported) {
            this.sizeViperMastertape = j11;
        }
    }

    public void setSk(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727146553230405L).isSupported) {
            this.f64249sk = str;
        }
    }

    public void setSongSource(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726944689764422L).isSupported) {
            this.songSource = i11;
        }
    }

    public void setSongType(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727846632910400L).isSupported) {
            this.songType = str;
        }
    }

    public void setSort(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726824430678594L).isSupported) {
            this.sort = i11;
        }
    }

    public void setSource(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727425726108742L).isSupported) {
            this.source = str;
        }
    }

    public void setSourceHash(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 726991934405697L).isSupported) {
            this.sourceHash = str;
        }
    }

    public void setSourceMode(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727829453040708L).isSupported) {
            this.sourceMode = i11;
        }
    }

    public void setSourceType(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727460085847622L).isSupported) {
            this.sourceType = str;
        }
    }

    public void setSpecialId(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726927509895234L).isSupported) {
            this.specialId = i11;
        }
    }

    public void setSqHash(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727339826761794L).isSupported) {
            this.sqHash = str;
        }
    }

    public void setSqSize(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727348416696388L).isSupported) {
            this.sqSize = j11;
        }
    }

    public void setSrctype(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727468675782720L).isSupported) {
            this.srctype = i11;
        }
    }

    public KGMusic setTag(int i11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 726708466559559L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGMusic) swordProxyResultProxy1Arg.result;
            }
        }
        this.tag = i11;
        return this;
    }

    public void setTagGenre0(@IntRange(from = MediaDecoder.PTS_NONE, to = MediaDecoder.PTS_EOS) long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726394933942342L).isSupported) {
            this.tagGenre0 = j11;
        }
    }

    @Override // com.kugou.android.common.entity.ISong
    public void setTagIdSet(HashSet<Integer> hashSet) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(hashSet, this, 726631157147205L).isSupported) {
            this.tagIdSet = hashSet;
        }
    }

    public void setTopic(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727172323034691L).isSupported) {
            this.topic = str;
        }
    }

    public void setTrackID(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 727159438132800L).isSupported) {
            this.trackID = j11;
        }
    }

    public void setTrackName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727060653883457L).isSupported) {
            this.trackName = str;
        }
    }

    public void setUgcReviewed(int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 727009114274885L).isSupported) {
            this.ugcReviewed = i11;
        }
    }

    public void setUpdateFeeStatusTime(long j11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 726781481005120L).isSupported) {
            this.updateFeeStatusTime = j11;
        }
    }

    public void setUserPlay(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 727863812779588L).isSupported) {
            this.isUserPlay = z11;
            if (z11) {
                setInitiativePlay(true);
            }
        }
    }

    public void setUserSetLanguage(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726656926951491L).isSupported) {
            this.isUserSetLanguage = z11;
        }
    }

    public void setUserSetPublishYear(boolean z11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 726661221918788L).isSupported) {
            this.isUserSetPublishYear = z11;
        }
    }

    public void setmSpecialOrAlbumName(String str) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy1Arg(str, this, 727434316043840L).isSupported) {
            this.mSpecialOrAlbumName = str;
        }
    }

    public String toHashRelatedString() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727730668791365L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.sid + ", ");
        sb2.append(this.displayName + ", ");
        sb2.append(this.hashValue + ", ");
        sb2.append(this.hash320 + ", ");
        sb2.append(this.sqHash + ", ");
        return sb2.toString();
    }

    public JSONObject toJSONObject() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 727820863106114L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (JSONObject) swordProxyResultProxy0Arg.result;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("has_accompany", this.has_accompany);
            jSONObject.put("accompanimentHash", this.accompanimentHash);
            jSONObject.put("accompanimentTime", this.accompanimentTime);
            jSONObject.put("accompanimentId", this.accompanimentId);
            jSONObject.put("albumID", this.albumID);
            jSONObject.put("albumMatchTime", this.albumMatchTime);
            jSONObject.put("albumName", this.albumName);
            jSONObject.put("artistID", this.artistID);
            jSONObject.put("artistName", this.artistName);
            jSONObject.put(MediaFormat.KEY_BIT_RATE, this.bitrate);
            jSONObject.put("charge", this.charge);
            jSONObject.put("displayName", this.displayName);
            jSONObject.put("duration", this.duration);
            jSONObject.put("feeType", this.feeType);
            jSONObject.put("fullName", this.fullName);
            jSONObject.put("genre", this.genre);
            jSONObject.put("genreId", this.genreId);
            jSONObject.put("hash320", this.hash320);
            jSONObject.put("hashType", this.hashType);
            jSONObject.put("hashValue", this.hashValue);
            jSONObject.put("imgUrl", this.imgUrl);
            jSONObject.put("isExclusivePublish", this.isExclusivePublish);
            jSONObject.put("isInsertPlay", this.isInsertPlay);
            jSONObject.put("isnew", this.isnew);
            jSONObject.put("m4aHash", this.m4aHash);
            jSONObject.put("m4aSize", this.m4aSize);
            jSONObject.put("m4aUrl", this.m4aUrl);
            jSONObject.put("musicpath", this.musicpath);
            jSONObject.put("mvHashValue", this.mvHashValue);
            jSONObject.put("mvMatchTime", this.mvMatchTime);
            jSONObject.put("mvTracks", this.mvTracks);
            jSONObject.put("mvType", this.mvType);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, this.sid);
            jSONObject.put("size", this.size);
            jSONObject.put("size320", this.size320);
            jSONObject.put("source", this.source);
            jSONObject.put("sourceType", this.sourceType);
            jSONObject.put("songSource", this.songSource);
            jSONObject.put("sourceHash", this.sourceHash);
            jSONObject.put("sqHash", this.sqHash);
            jSONObject.put("sqSize", this.sqSize);
            jSONObject.put("srctype", this.srctype);
            jSONObject.put("trackID", this.trackID);
            jSONObject.put("trackName", this.trackName);
            jSONObject.put("feeAlbumId", this.feeAlbumId);
            jSONObject.put("channelCommentId", this.channelCommentId);
            jSONObject.put(QueueInfoEntity.HALL_ID, this.hallId);
            jSONObject.put("mixId", this.mixId);
            jSONObject.put("audioId", this.audioId);
            jSONObject.put("authorId", this.authorId);
            jSONObject.put("specialId", this.specialId);
            jSONObject.put("globalCollectionId", this.globalCollectionId);
            jSONObject.put("rankId", this.rankId);
            jSONObject.put("id", this.f64248id);
            jSONObject.put("curMark", this.curMark);
            jSONObject.put("remark", this.remark);
            jSONObject.put("topic", this.topic);
            jSONObject.put("ugcReviewed", this.ugcReviewed);
            jSONObject.put("qualityFeeSource", this.qualityFeeSource);
            jSONObject.put("songSource", this.songSource);
            jSONObject.put("failProcess", this.failProcess);
            jSONObject.put("payType", this.payType);
            jSONObject.put("musicFeeType", this.musicFeeType);
            jSONObject.put("updateFeeStatusTime", this.updateFeeStatusTime);
            jSONObject.put("maskOfForceDownload", this.maskOfForceDownload);
            jSONObject.put("oldCpy", this.oldCpy);
            jSONObject.put("curMark", this.curMark);
            jSONObject.put("playListId", this.playListId);
            jSONObject.put("playListCreateListId", this.playListCreateListId);
            jSONObject.put("playListType", this.playListType);
            jSONObject.put("playListName", this.playListName);
            jSONObject.put("playListCreateUserId", this.playListCreateUserId);
            jSONObject.put("playListCloudListId", this.playListCloudListId);
            jSONObject.put("playListSource", this.playListSource);
            jSONObject.put("musicLinkSource", this.musicLinkSource);
            jSONObject.put("mSpecialOrAlbumName", this.mSpecialOrAlbumName);
            jSONObject.put("musiclibId", this.musiclibId);
            jSONObject.put("playListCreateUserName", this.playListCreateUserName);
            jSONObject.put("mPlayListPicPath", this.mPlayListPicPath);
            jSONObject.put("publishYear", this.publishYear);
            jSONObject.put("publishYearMatchTime", this.publishYearMatchTime);
            jSONObject.put("isUserSetPublishYear", this.isUserSetPublishYear);
            jSONObject.put("language", this.language);
            jSONObject.put("languageMatchTime", this.languageMatchTime);
            jSONObject.put("isUserSetLanguage", this.isUserSetLanguage);
            jSONObject.put("isReset", this.isReset);
            jSONObject.put("sk", this.f64249sk);
            jSONObject.put("ext_params", this.extParams);
            MusicCloudInfo musicCloudInfo = getMusicCloudInfo();
            if (musicCloudInfo != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mixId", musicCloudInfo.getMixId());
                jSONObject2.put("audio_id", musicCloudInfo.getAudioId());
                jSONObject2.put("fileHash", musicCloudInfo.d());
                jSONObject2.put("fileLength", musicCloudInfo.e());
                jSONObject2.put("qualityType", musicCloudInfo.h());
                jSONObject2.put("cloudExtName", musicCloudInfo.b());
                jSONObject2.put(FileModule.FileName, musicCloudInfo.f());
                jSONObject.put("mMusicCloudInfo", jSONObject2);
            }
            if (getSingerInfos() != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < getSingerInfos().length; i11++) {
                    JSONObject jSONObject3 = new JSONObject();
                    SingerInfo singerInfo = getSingerInfos()[i11];
                    jSONObject3.put("id", singerInfo.getSingerId());
                    jSONObject3.put("name", singerInfo.getSingerName());
                    jSONArray.put(jSONObject3);
                }
                jSONObject.put("singer_info", jSONArray);
            }
            jSONObject.put("isPlayMusicCloud", this.isPlayMusicCloud);
            jSONObject.put("extName", this.extname);
            jSONObject.put("guessYouLikeMark", getGuessYouLikeMark());
            jSONObject.put("audioType", getAudioType());
            jSONObject.put("sort", getSort());
            jSONObject.put("audioIndex", getAudioIndex());
            if (getRecSongInfo() != null) {
                jSONObject.put("recSongInfo", getRecSongInfo().toJsonObject());
            }
            if (getExtraInfo() != null) {
                jSONObject.put("extraInfo", getExtraInfo().toJsonObj());
            }
            jSONObject.put("guessYouLikeBiString", getGuessYouLikeBiString());
            MusicTransParamEnenty.toJSONObject(jSONObject, this);
            jSONObject.put("musicSource", getMusicSource());
            jSONObject.put("oldMixId", getMixId());
            jSONObject.put("musicLinkExtInfo", getMusicLinkExtInfo());
            jSONObject.put("ai_song_id", getAISongId());
            jSONObject.put("ai_song_ext", AISongExt.e(getAISongExt()));
            jSONObject.put("hashHigh", this.hashHigh);
            jSONObject.put("sizeHigh", this.sizeHigh);
            jSONObject.put("qualityMap", this.qualityMap);
            jSONObject.put("hashViperMastertape", this.hashViperMastertape);
            jSONObject.put("sizeViperMastertape", this.sizeViperMastertape);
            jSONObject.put("classMapAttr0", getClassMapAttr0());
            jSONObject.put("ipMapAttr0", getIpMapAttr0());
            jSONObject.put("post_count", this.postCount);
            jSONObject.put("play_count", this.playCount);
        } catch (JSONException e11) {
            a2.l0(e11);
        }
        return jSONObject;
    }

    public KGFile toKGFile(SongQuality songQuality) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 727520215390788L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGFile) swordProxyResultProxy1Arg.result;
            }
        }
        return toKGFile(songQuality, false);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        if (SwordSwitches.switches8 == null || !SwordProxy.proxy2Arg(parcel, Integer.valueOf(i11), this, 727494445586502L).isSupported) {
            parcel.writeLong(this.sid);
            parcel.writeString(this.displayName);
            parcel.writeString(this.trackName);
            parcel.writeString(this.albumName);
            parcel.writeLong(this.albumID);
            parcel.writeLong(this.trackID);
            parcel.writeString(this.artistName);
            parcel.writeString(this.genre);
            parcel.writeLong(this.artistID);
            parcel.writeLong(this.size);
            parcel.writeString(this.hashValue);
            parcel.writeString(this.musicpath);
            parcel.writeInt(this.bitrate);
            parcel.writeLong(this.duration);
            parcel.writeString(this.m4aHash);
            parcel.writeLong(this.m4aSize);
            parcel.writeString(this.m4aUrl);
            parcel.writeString(this.hash320);
            parcel.writeLong(this.size320);
            parcel.writeString(this.sqHash);
            parcel.writeLong(this.sqSize);
            parcel.writeString(this.mvHashValue);
            parcel.writeInt(this.mvTracks);
            parcel.writeInt(this.mvType);
            parcel.writeLong(this.mvMatchTime);
            parcel.writeInt(this.isExclusivePublish ? 1 : 0);
            parcel.writeInt(this.feeType);
            parcel.writeInt(this.isnew);
            parcel.writeString(this.fullName);
            parcel.writeString(this.source);
            parcel.writeInt(this.srctype);
            parcel.writeInt(this.isInsertPlay);
            parcel.writeInt(this.hashType);
            parcel.writeString(this.imgUrl);
            parcel.writeString(this.sourceType);
            parcel.writeString(this.sourceHash);
            parcel.writeLong(this.fileId);
            parcel.writeInt(this.charge);
            parcel.writeInt(this.maskOfForceDownload);
            parcel.writeString(this.behavior);
            parcel.writeString(this.module);
            parcel.writeInt(this.songSource);
            parcel.writeString(this.accompanimentHash);
            parcel.writeLong(this.accompanimentTime);
            parcel.writeInt(this.accompanimentId);
            parcel.writeInt(this.has_accompany);
            parcel.writeInt(this.inList);
            parcel.writeString(this.feeAlbumId);
            parcel.writeString(this.channelCommentId);
            parcel.writeLong(this.mixId);
            parcel.writeLong(this.audioId);
            parcel.writeInt(this.authorId);
            parcel.writeInt(this.specialId);
            parcel.writeInt(this.rankId);
            parcel.writeLong(this.f64248id);
            parcel.writeString(this.curMark);
            parcel.writeString(this.remark);
            parcel.writeString(this.topic);
            parcel.writeInt(this.ugcReviewed);
            parcel.writeInt(this.qualityFeeSource);
            parcel.writeString(this.songType);
            parcel.writeInt(this.failProcess);
            parcel.writeInt(this.payType);
            parcel.writeString(this.musicFeeType);
            parcel.writeLong(this.updateFeeStatusTime);
            parcel.writeInt(this.fileEncryptType);
            parcel.writeInt(this.oldCpy);
            parcel.writeInt(this.isFileDownloaded ? 1 : 0);
            parcel.writeInt(this.isPlayMusicCloud ? 1 : 0);
            parcel.writeString(this.curMark);
            parcel.writeInt(this.playListId);
            parcel.writeInt(this.playListCreateListId);
            parcel.writeInt(this.playListType);
            parcel.writeString(this.playListName);
            parcel.writeLong(this.playListCreateUserId);
            parcel.writeInt(this.playListCloudListId);
            parcel.writeInt(this.playListSource);
            parcel.writeInt(this.musicLinkSource);
            parcel.writeInt(this.musiclibId);
            parcel.writeString(this.playListCreateUserName);
            parcel.writeString(this.mPlayListPicPath);
            parcel.writeParcelableArray(this.singerInfos, i11);
            parcel.writeParcelable(this.mMusicCloudInfo, i11);
            parcel.writeString(this.extname);
            parcel.writeString(this.mSpecialOrAlbumName);
            parcel.writeInt(this.guessYouLikeMark);
            parcel.writeInt(this.audioType);
            parcel.writeInt(this.sort);
            parcel.writeInt(this.audioIndex);
            parcel.writeParcelable(this.recSongInfo, i11);
            parcel.writeString(this.publishYear);
            parcel.writeLong(this.publishYearMatchTime);
            parcel.writeInt(this.isUserSetPublishYear ? 1 : 0);
            parcel.writeString(this.language);
            parcel.writeLong(this.languageMatchTime);
            parcel.writeInt(this.isUserSetLanguage ? 1 : 0);
            parcel.writeInt(this.isReset ? 1 : 0);
            parcel.writeString(this.guessYouLikeBiString);
            parcel.writeString(this.f64249sk);
            MusicTransParamEnenty.toParcel(parcel, i11, this);
            parcel.writeInt(this.musicSource);
            parcel.writeLong(this.oldMixId);
            parcel.writeParcelable(this.extraInfo, i11);
            parcel.writeString(this.musicLinkExtInfo);
            parcel.writeString(this.extParams);
            parcel.writeString(this.globalCollectionId);
            parcel.writeInt(this.canPlay);
            parcel.writeInt(this.genTing);
            parcel.writeString(this.addUserIds);
            parcel.writeLong(this.aiSongId);
            parcel.writeParcelable(this.aiSongExt, i11);
            parcel.writeString(this.hashHigh);
            parcel.writeLong(this.sizeHigh);
            parcel.writeLong(this.qualityMap);
            parcel.writeString(this.hallId);
            parcel.writeInt(this.initiativePlay ? 1 : 0);
            parcel.writeInt(this.quality);
            parcel.writeString(this.hashViperMastertape);
            parcel.writeLong(this.sizeViperMastertape);
            parcel.writeLong(getClassMapAttr0());
            parcel.writeLong(getIpMapAttr0());
        }
    }

    public static String makeFileKey(String str, SongQuality songQuality, long j11) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(str, songQuality, Long.valueOf(j11), null, 727537395260480L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (String) swordProxyResultProxy3Arg.result;
            }
        }
        return str + VLConstants.PROPERTY_KEY_DATA_DIVIDER + songQuality.getType() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + j11;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0142  */
    /* JADX WARN: Code duplicated, block: B:44:0x018d  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e2  */
    public KGFile toKGFile(SongQuality songQuality, boolean z11) {
        String hashValue;
        long sizeViperMastertape;
        String strMakeFileKey;
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(songQuality, Boolean.valueOf(z11), this, 727524510358085L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (KGFile) swordProxyResultProxy2Arg.result;
            }
        }
        KGFile kGFile = new KGFile();
        kGFile.x3(getHashValue());
        SongQuality songQuality2 = SongQuality.QUALITY_NONE;
        int type = songQuality2.getType();
        switch (b.$SwitchMap$com$kugou$common$entity$SongQuality[songQuality.ordinal()]) {
            case 1:
                if (!hasViperMasterTape()) {
                    return toKGFile(SongQuality.QUALITY_HIFI_HIGH, z11);
                }
                songQuality2 = SongQuality.QUALITY_VIPER_MASTERTAPE;
                type = songQuality2.getType();
                hashValue = TextUtils.isEmpty(getHashViperMastertape()) ? getHashValue() : getHashViperMastertape();
                sizeViperMastertape = getSizeViperMastertape();
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            case 2:
                if (!TextUtils.isEmpty(getHashHigh()) || z.c(getQualityMap())) {
                    songQuality2 = SongQuality.QUALITY_HIFI_HIGH;
                    type = songQuality2.getType();
                    hashValue = TextUtils.isEmpty(getHashHigh()) ? getHashValue() : getHashHigh();
                    sizeViperMastertape = getSizeHigh();
                }
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            case 3:
                if (!TextUtils.isEmpty(getSqHash())) {
                    songQuality2 = SongQuality.QUALITY_SUPER;
                    type = songQuality2.getType();
                    hashValue = getSqHash();
                    sizeViperMastertape = getSqSize();
                }
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            case 4:
                if (!TextUtils.isEmpty(getHash320())) {
                    songQuality2 = SongQuality.QUALITY_HIGHEST;
                    type = songQuality2.getType();
                    hashValue = getHash320();
                    sizeViperMastertape = getSize320();
                }
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            case 5:
                if (!TextUtils.isEmpty(getHashValue())) {
                    songQuality2 = SongQuality.QUALITY_STANDARD;
                    type = songQuality2.getType();
                    hashValue = getHashValue();
                    sizeViperMastertape = getSize();
                }
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            case 6:
                if (!TextUtils.isEmpty(getHashValue())) {
                    songQuality2 = SongQuality.QUALITY_LOW;
                    type = songQuality2.getType();
                    hashValue = getHashValue();
                    sizeViperMastertape = getM4aSize();
                }
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
            default:
                hashValue = "";
                sizeViperMastertape = 0;
                kGFile.U3(type);
                kGFile.P2(hashValue);
                kGFile.S2(sizeViperMastertape);
                kGFile.x3(getHashValue());
                kGFile.Q3(isPlayMusicCloud());
                kGFile.X3(getArtistName());
                kGFile.h4(getTrackName());
                kGFile.j2(getAlbumName());
                kGFile.H2(getDuration());
                kGFile.r2(getBitrate());
                kGFile.y3(getDisplayName());
                if (getIsMusicCloud()) {
                    kGFile.v2(true);
                    kGFile.P2(getMusicCloudInfo().d());
                    kGFile.q3(getMusicCloudInfo().getMixId());
                    kGFile.S2(getMusicCloudInfo().e());
                    kGFile.U3(getMusicCloudInfo().h());
                    kGFile.L2(getMusicCloudInfo().b());
                    kGFile.k2(getMusicCloudInfo().getAudioId());
                    kGFile.x2(20);
                } else {
                    kGFile.x2(1);
                    kGFile.q3(getMixId());
                    kGFile.L2(getExtname());
                }
                if (z11) {
                    strMakeFileKey = makeDownFileKey(kGFile.P(), getHashValue(), songQuality2, getMixId());
                } else {
                    strMakeFileKey = makeFileKey(songQuality2);
                }
                kGFile.T2(strMakeFileKey);
                kGFile.Z2(getGuessYouLikeMark());
                kGFile.m2(getAudioType());
                kGFile.a4(getSort());
                kGFile.l2(getAudioIndex());
                kGFile.Y2(getGuessYouLikeBiString());
                kGFile.v2(getCharge() > 0);
                kGFile.b4(getSource());
                kGFile.p2(this.behavior);
                kGFile.r3(this.module);
                kGFile.i2(getFeeAlbumId());
                kGFile.c4(getSourceHash());
                kGFile.Q2(getFileId());
                kGFile.k2(getAudioId());
                kGFile.M2(getFailProcess());
                kGFile.I3(getPayType());
                kGFile.s3(getMusicFeeType());
                kGFile.j4(getUpdateFeeStatusTime());
                kGFile.A3(getOldCpy());
                kGFile.T3(getCharge());
                kGFile.u3(this.musicLinkSource);
                kGFile.k3(getMaskOfForceDownload());
                kGFile.m4(this.mSpecialOrAlbumName);
                kGFile.setMusicTransParamEnenty(getMusicTransParamEnenty());
                kGFile.Y3(this.f64249sk);
                kGFile.w3(getMusicSource());
                kGFile.t3(getMusicLinkExtInfo());
                kGFile.a(getExtraInfo());
                kGFile.u2(this.channelCommentId);
                kGFile.a3(this.hallId);
                kGFile.w2(getClassMapAttr0());
                kGFile.f3(getIpMapAttr0());
                return kGFile;
        }
    }

    @Deprecated
    public static List<KGSong> toKgSongArray(List<? extends KGMusic> list) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, null, 727709193954880L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (List) swordProxyResultProxy1Arg.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(list.get(i11).buildKgSong());
        }
        return arrayList;
    }

    public KGMusic(String str) {
        this.gif_id = -1;
        this.postCount = -1;
        this.playCount = 0L;
        this.ignoreAlubmBuyDialog = false;
        this.aiSongId = 0L;
        this.sid = -1L;
        this.f64248id = -1L;
        this.fileId = -1L;
        this.hashType = -100;
        this.feeType = -1;
        this.fullName = "";
        this.sourceType = "";
        this.genreId = -1;
        this.albumMatchTime = 0L;
        this.isInsertPlay = 0;
        this.sourceMode = -1;
        this.oldCpy = -1;
        this.mDownloadStatus = 0;
        this.audioType = 0;
        this.sort = 0;
        this.audioIndex = 0;
        this.fromLocalMusic = false;
        this.isUserPlay = false;
        this.initiativePlay = false;
        this.maskOfForceDownload = -1;
        this.guessYouLikeMark = -1;
        this.guessYouLikeBiString = "";
        this.source = str;
    }

    public KGMusic(Parcel parcel) {
        this.gif_id = -1;
        this.postCount = -1;
        this.playCount = 0L;
        this.ignoreAlubmBuyDialog = false;
        this.aiSongId = 0L;
        this.sid = -1L;
        this.f64248id = -1L;
        this.fileId = -1L;
        this.hashType = -100;
        this.feeType = -1;
        this.fullName = "";
        this.source = "未知来源";
        this.sourceType = "";
        this.genreId = -1;
        this.albumMatchTime = 0L;
        this.isInsertPlay = 0;
        this.sourceMode = -1;
        this.oldCpy = -1;
        this.mDownloadStatus = 0;
        this.audioType = 0;
        this.sort = 0;
        this.audioIndex = 0;
        this.fromLocalMusic = false;
        this.isUserPlay = false;
        this.initiativePlay = false;
        this.maskOfForceDownload = -1;
        this.guessYouLikeMark = -1;
        this.guessYouLikeBiString = "";
        this.sid = parcel.readLong();
        this.displayName = parcel.readString();
        this.trackName = parcel.readString();
        this.albumName = parcel.readString();
        this.albumID = parcel.readLong();
        this.trackID = parcel.readLong();
        this.artistName = parcel.readString();
        this.genre = parcel.readString();
        this.artistID = parcel.readLong();
        this.size = parcel.readLong();
        this.hashValue = parcel.readString();
        this.musicpath = parcel.readString();
        this.bitrate = parcel.readInt();
        this.duration = parcel.readLong();
        setM4aHash(parcel.readString());
        this.m4aSize = parcel.readLong();
        this.m4aUrl = parcel.readString();
        this.hash320 = parcel.readString();
        this.size320 = parcel.readLong();
        this.sqHash = parcel.readString();
        this.sqSize = parcel.readLong();
        this.mvHashValue = parcel.readString();
        this.mvTracks = parcel.readInt();
        this.mvType = parcel.readInt();
        this.mvMatchTime = parcel.readLong();
        this.isExclusivePublish = parcel.readInt() == 1;
        this.feeType = parcel.readInt();
        this.isnew = parcel.readInt();
        this.fullName = parcel.readString();
        this.source = parcel.readString();
        this.srctype = parcel.readInt();
        this.isInsertPlay = parcel.readInt();
        setHashType(parcel.readInt());
        this.imgUrl = parcel.readString();
        this.sourceType = parcel.readString();
        this.sourceHash = parcel.readString();
        this.fileId = parcel.readLong();
        this.charge = parcel.readInt();
        this.maskOfForceDownload = parcel.readInt();
        this.behavior = parcel.readString();
        this.module = parcel.readString();
        this.songSource = parcel.readInt();
        this.accompanimentHash = parcel.readString();
        this.accompanimentTime = parcel.readLong();
        this.accompanimentId = parcel.readInt();
        this.has_accompany = parcel.readInt();
        this.inList = parcel.readInt();
        this.feeAlbumId = parcel.readString();
        this.channelCommentId = parcel.readString();
        this.mixId = parcel.readLong();
        this.audioId = parcel.readLong();
        this.authorId = parcel.readInt();
        this.specialId = parcel.readInt();
        this.rankId = parcel.readInt();
        this.f64248id = parcel.readLong();
        this.curMark = parcel.readString();
        this.remark = parcel.readString();
        this.topic = parcel.readString();
        this.ugcReviewed = parcel.readInt();
        this.qualityFeeSource = parcel.readInt();
        this.songType = parcel.readString();
        this.failProcess = parcel.readInt();
        this.payType = parcel.readInt();
        this.musicFeeType = parcel.readString();
        this.updateFeeStatusTime = parcel.readLong();
        this.fileEncryptType = parcel.readInt();
        this.oldCpy = parcel.readInt();
        this.isFileDownloaded = parcel.readInt() == 1;
        this.isPlayMusicCloud = parcel.readInt() == 1;
        this.curMark = parcel.readString();
        this.playListId = parcel.readInt();
        this.playListCreateListId = parcel.readInt();
        this.playListType = parcel.readInt();
        this.playListName = parcel.readString();
        this.playListCreateUserId = parcel.readLong();
        this.playListCloudListId = parcel.readInt();
        this.playListSource = parcel.readInt();
        this.musicLinkSource = parcel.readInt();
        this.musiclibId = parcel.readInt();
        this.playListCreateUserName = parcel.readString();
        this.mPlayListPicPath = parcel.readString();
        Parcelable[] parcelableArray = parcel.readParcelableArray(SingerInfo.class.getClassLoader());
        if (parcelableArray != null) {
            this.singerInfos = (SingerInfo[]) Arrays.copyOf(parcelableArray, parcelableArray.length, SingerInfo[].class);
        }
        this.mMusicCloudInfo = (MusicCloudInfo) parcel.readParcelable(MusicCloudInfo.class.getClassLoader());
        this.extname = parcel.readString();
        this.mSpecialOrAlbumName = parcel.readString();
        this.guessYouLikeMark = parcel.readInt();
        setAudioType(parcel.readInt());
        setSort(parcel.readInt());
        setAudioIndex(parcel.readInt());
        this.recSongInfo = (RecSongInfo) parcel.readParcelable(RecSongInfo.class.getClassLoader());
        this.publishYear = parcel.readString();
        this.publishYearMatchTime = parcel.readLong();
        this.isUserSetPublishYear = parcel.readInt() == 1;
        this.language = parcel.readString();
        this.languageMatchTime = parcel.readLong();
        this.isUserSetLanguage = parcel.readInt() == 1;
        this.isReset = parcel.readInt() == 1;
        this.guessYouLikeBiString = parcel.readString();
        this.f64249sk = parcel.readString();
        MusicTransParamEnenty.toEntity(parcel, this);
        this.musicSource = parcel.readInt();
        this.oldMixId = parcel.readLong();
        this.extraInfo = (ExtraInfo) parcel.readParcelable(ExtraInfo.class.getClassLoader());
        this.musicLinkExtInfo = parcel.readString();
        this.extParams = parcel.readString();
        this.globalCollectionId = parcel.readString();
        this.canPlay = parcel.readInt();
        this.genTing = parcel.readInt();
        this.addUserIds = parcel.readString();
        this.aiSongId = parcel.readLong();
        this.aiSongExt = (AISongExt) parcel.readParcelable(AISongExt.class.getClassLoader());
        this.hashHigh = parcel.readString();
        this.sizeHigh = parcel.readLong();
        this.qualityMap = parcel.readLong();
        this.hallId = parcel.readString();
        this.initiativePlay = parcel.readInt() == 1;
        this.quality = parcel.readInt();
        this.hashViperMastertape = parcel.readString();
        this.sizeViperMastertape = parcel.readLong();
        this.classMapAttr0 = parcel.readLong();
        setIpMapAttr0(parcel.readLong());
    }
}
