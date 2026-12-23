# Get post

GET

/2/status/{id}

Select code sampleFetchcURL

```
const url = 'https://api.fxtwitter.com/2/status/20?about_account=1&lang=es';
const options = {method: 'GET'};

try {
  const response = await fetch(url, options);
  const data = await response.json();
  console.log(data);
} catch (error) {
  console.error(error);
}
```

```
curl --request GET \
  --url 'https://api.fxtwitter.com/2/status/20?about_account=1&lang=es'
```

- FxTwitter API host

Returns one X/Twitter post by snowflake ID. Optional `about_account` / `aboutAccount` adds account metadata when present.

## Parameters

[Section titled “Parameters”](https://docs.fxembed.com/api/twitter/operations/2statusid/#parameters)

### Path Parameters

[Section titled “Path Parameters”](https://docs.fxembed.com/api/twitter/operations/2statusid/#path-parameters)

**id**

required

string

/^\\d{2,20}$/

##### Example

```
20
```

Tweet/post snowflake ID (numeric string)

### Query Parameters

[Section titled “Query Parameters”](https://docs.fxembed.com/api/twitter/operations/2statusid/#query-parameters)

**about\_account**

string

##### Example

```
1
```

If truthy, include `about_account` on author when available

**aboutAccount**

string

Alias for about\_account

**lang**

string

##### Example

```
es
```

Target language (ISO 639-1 or 639-5, e.g. `en`, `es`, `zh-cn`) for inline X translations when available; falls back to translation API if missing

## Responses

[Section titled “Responses”](https://docs.fxembed.com/api/twitter/operations/2statusid/#responses)

### 200

[Section titled “200”](https://docs.fxembed.com/api/twitter/operations/2statusid/#200)

Post payload (check `code` for upstream errors mirrored as HTTP status)

Media typeapplication/json

object

**code**

required

HTTP-style status; mirrors response status code

number

**status**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-0-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-0-1)
- [unknown](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-0-2)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-1-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-1-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-2-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-2-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-2-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-2-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-3-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-3-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-4-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-4-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-5-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-5-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-6-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-6-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-6-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-7-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-7-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-8-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-8-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-9-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-9-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

Focal post, or a tombstone when the post is unavailable

nullable

**thread**

required

Array

nullable

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-10-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-10-1)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-11-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-11-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-12-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-12-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-12-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-12-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-13-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-13-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-14-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-14-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-15-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-15-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-16-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-16-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-16-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-17-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-17-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-18-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-18-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-19-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-19-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

##### Example

```
{
  "status": {
    "type": "status",
    "quote": {
      "type": "tombstone",
      "provider": "twitter",
      "reason": "deleted",
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      }
    },
    "author": {
      "type": "profile",
      "verification": {
        "type": "organization"
      }
    },
    "media": {
      "external": {
        "type": "video"
      },
      "photos": [
        {
          "type": "photo"
        }
      ],
      "videos": [
        {
          "type": "video",
          "formats": [
            {
              "container": "mp4",
              "codec": "h264"
            }
          ],
          "publisher": {
            "type": "profile",
            "verification": {
              "type": "organization"
            }
          }
        }
      ],
      "all": [
        {
          "type": "photo"
        }
      ],
      "mosaic": {
        "type": "mosaic_photo"
      },
      "broadcast": {
        "state": "LIVE",
        "orientation": "landscape"
      }
    },
    "embed_card": "tweet",
    "provider": "twitter",
    "community": {
      "admin": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "creator": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "join_policy": "Open",
      "invites_policy": "MemberInvitesAllowed"
    },
    "article": {
      "cover_media": {
        "media_info": {
          "__typename": "ApiImage"
        }
      },
      "content": {
        "blocks": [],
        "entityMap": []
      },
      "media_entities": [
        {
          "media_info": {
            "__typename": "ApiImage"
          }
        }
      ]
    }
  },
  "thread": [
    {
      "type": "status",
      "quote": {
        "type": "tombstone",
        "provider": "twitter",
        "reason": "deleted",
        "author": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        }
      },
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "media": {
        "external": {
          "type": "video"
        },
        "photos": [
          {
            "type": "photo"
          }
        ],
        "videos": [
          {
            "type": "video",
            "formats": [
              {
                "container": "mp4",
                "codec": "h264"
              }
            ],
            "publisher": {
              "type": "profile",
              "verification": {
                "type": "organization"
              }
            }
          }
        ],
        "all": [
          {
            "type": "photo"
          }
        ],
        "mosaic": {
          "type": "mosaic_photo"
        },
        "broadcast": {
          "state": "LIVE",
          "orientation": "landscape"
        }
      },
      "embed_card": "tweet",
      "provider": "twitter",
      "community": {
        "admin": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "creator": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "join_policy": "Open",
        "invites_policy": "MemberInvitesAllowed"
      },
      "article": {
        "cover_media": {
          "media_info": {
            "__typename": "ApiImage"
          }
        },
        "content": {
          "blocks": [],
          "entityMap": []
        },
        "media_entities": [
          {
            "media_info": {
              "__typename": "ApiImage"
            }
          }
        ]
      }
    }
  ],
  "author": {
    "type": "profile",
    "verification": {
      "type": "organization"
    }
  }
}
```

### 400

[Section titled “400”](https://docs.fxembed.com/api/twitter/operations/2statusid/#400)

Invalid path or query parameters

Media typeapplication/json

object

**code**

required

number

Allowed values: 400

**message**

required

string

##### Example

```
{
  "code": 400
}
```

### 401

[Section titled “401”](https://docs.fxembed.com/api/twitter/operations/2statusid/#401)

Private or unavailable post

Media typeapplication/json

object

**code**

required

HTTP-style status; mirrors response status code

number

**status**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-20-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-20-1)
- [unknown](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-20-2)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-21-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-21-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-22-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-22-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-22-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-22-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-23-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-23-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-24-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-24-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-25-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-25-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-26-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-26-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-26-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-27-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-27-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-28-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-28-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-29-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-29-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

Focal post, or a tombstone when the post is unavailable

nullable

**thread**

required

Array

nullable

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-30-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-30-1)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-31-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-31-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-32-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-32-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-32-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-32-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-33-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-33-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-34-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-34-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-35-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-35-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-36-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-36-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-36-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-37-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-37-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-38-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-38-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-39-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-39-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

##### Example

```
{
  "status": {
    "type": "status",
    "quote": {
      "type": "tombstone",
      "provider": "twitter",
      "reason": "deleted",
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      }
    },
    "author": {
      "type": "profile",
      "verification": {
        "type": "organization"
      }
    },
    "media": {
      "external": {
        "type": "video"
      },
      "photos": [
        {
          "type": "photo"
        }
      ],
      "videos": [
        {
          "type": "video",
          "formats": [
            {
              "container": "mp4",
              "codec": "h264"
            }
          ],
          "publisher": {
            "type": "profile",
            "verification": {
              "type": "organization"
            }
          }
        }
      ],
      "all": [
        {
          "type": "photo"
        }
      ],
      "mosaic": {
        "type": "mosaic_photo"
      },
      "broadcast": {
        "state": "LIVE",
        "orientation": "landscape"
      }
    },
    "embed_card": "tweet",
    "provider": "twitter",
    "community": {
      "admin": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "creator": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "join_policy": "Open",
      "invites_policy": "MemberInvitesAllowed"
    },
    "article": {
      "cover_media": {
        "media_info": {
          "__typename": "ApiImage"
        }
      },
      "content": {
        "blocks": [],
        "entityMap": []
      },
      "media_entities": [
        {
          "media_info": {
            "__typename": "ApiImage"
          }
        }
      ]
    }
  },
  "thread": [
    {
      "type": "status",
      "quote": {
        "type": "tombstone",
        "provider": "twitter",
        "reason": "deleted",
        "author": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        }
      },
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "media": {
        "external": {
          "type": "video"
        },
        "photos": [
          {
            "type": "photo"
          }
        ],
        "videos": [
          {
            "type": "video",
            "formats": [
              {
                "container": "mp4",
                "codec": "h264"
              }
            ],
            "publisher": {
              "type": "profile",
              "verification": {
                "type": "organization"
              }
            }
          }
        ],
        "all": [
          {
            "type": "photo"
          }
        ],
        "mosaic": {
          "type": "mosaic_photo"
        },
        "broadcast": {
          "state": "LIVE",
          "orientation": "landscape"
        }
      },
      "embed_card": "tweet",
      "provider": "twitter",
      "community": {
        "admin": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "creator": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "join_policy": "Open",
        "invites_policy": "MemberInvitesAllowed"
      },
      "article": {
        "cover_media": {
          "media_info": {
            "__typename": "ApiImage"
          }
        },
        "content": {
          "blocks": [],
          "entityMap": []
        },
        "media_entities": [
          {
            "media_info": {
              "__typename": "ApiImage"
            }
          }
        ]
      }
    }
  ],
  "author": {
    "type": "profile",
    "verification": {
      "type": "organization"
    }
  }
}
```

### 404

[Section titled “404”](https://docs.fxembed.com/api/twitter/operations/2statusid/#404)

Not found

Media typeapplication/json

object

**code**

required

HTTP-style status; mirrors response status code

number

**status**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-40-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-40-1)
- [unknown](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-40-2)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-41-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-41-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-42-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-42-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-42-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-42-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-43-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-43-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-44-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-44-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-45-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-45-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-46-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-46-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-46-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-47-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-47-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-48-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-48-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-49-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-49-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

Focal post, or a tombstone when the post is unavailable

nullable

**thread**

required

Array

nullable

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-50-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-50-1)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-51-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-51-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-52-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-52-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-52-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-52-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-53-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-53-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-54-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-54-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-55-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-55-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-56-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-56-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-56-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-57-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-57-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-58-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-58-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-59-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-59-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

##### Example

```
{
  "status": {
    "type": "status",
    "quote": {
      "type": "tombstone",
      "provider": "twitter",
      "reason": "deleted",
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      }
    },
    "author": {
      "type": "profile",
      "verification": {
        "type": "organization"
      }
    },
    "media": {
      "external": {
        "type": "video"
      },
      "photos": [
        {
          "type": "photo"
        }
      ],
      "videos": [
        {
          "type": "video",
          "formats": [
            {
              "container": "mp4",
              "codec": "h264"
            }
          ],
          "publisher": {
            "type": "profile",
            "verification": {
              "type": "organization"
            }
          }
        }
      ],
      "all": [
        {
          "type": "photo"
        }
      ],
      "mosaic": {
        "type": "mosaic_photo"
      },
      "broadcast": {
        "state": "LIVE",
        "orientation": "landscape"
      }
    },
    "embed_card": "tweet",
    "provider": "twitter",
    "community": {
      "admin": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "creator": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "join_policy": "Open",
      "invites_policy": "MemberInvitesAllowed"
    },
    "article": {
      "cover_media": {
        "media_info": {
          "__typename": "ApiImage"
        }
      },
      "content": {
        "blocks": [],
        "entityMap": []
      },
      "media_entities": [
        {
          "media_info": {
            "__typename": "ApiImage"
          }
        }
      ]
    }
  },
  "thread": [
    {
      "type": "status",
      "quote": {
        "type": "tombstone",
        "provider": "twitter",
        "reason": "deleted",
        "author": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        }
      },
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "media": {
        "external": {
          "type": "video"
        },
        "photos": [
          {
            "type": "photo"
          }
        ],
        "videos": [
          {
            "type": "video",
            "formats": [
              {
                "container": "mp4",
                "codec": "h264"
              }
            ],
            "publisher": {
              "type": "profile",
              "verification": {
                "type": "organization"
              }
            }
          }
        ],
        "all": [
          {
            "type": "photo"
          }
        ],
        "mosaic": {
          "type": "mosaic_photo"
        },
        "broadcast": {
          "state": "LIVE",
          "orientation": "landscape"
        }
      },
      "embed_card": "tweet",
      "provider": "twitter",
      "community": {
        "admin": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "creator": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "join_policy": "Open",
        "invites_policy": "MemberInvitesAllowed"
      },
      "article": {
        "cover_media": {
          "media_info": {
            "__typename": "ApiImage"
          }
        },
        "content": {
          "blocks": [],
          "entityMap": []
        },
        "media_entities": [
          {
            "media_info": {
              "__typename": "ApiImage"
            }
          }
        ]
      }
    }
  ],
  "author": {
    "type": "profile",
    "verification": {
      "type": "organization"
    }
  }
}
```

### 500

[Section titled “500”](https://docs.fxembed.com/api/twitter/operations/2statusid/#500)

Server or upstream failure

Media typeapplication/json

object

**code**

required

HTTP-style status; mirrors response status code

number

**status**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-60-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-60-1)
- [unknown](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-60-2)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-61-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-61-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-62-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-62-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-62-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-62-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-63-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-63-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-64-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-64-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-65-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-65-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-66-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-66-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-66-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-67-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-67-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-68-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-68-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-69-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-69-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

Focal post, or a tombstone when the post is unavailable

nullable

**thread**

required

Array

nullable

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-70-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-70-1)

object

**type**

required

Discriminator: single post/status (API v2).

string

Allowed values: status

**id**

required

string

**url**

required

string

**text**

required

string

**created\_at**

required

string

**created\_timestamp**

required

number

**likes**

required

number

**reposts**

required

number

**quotes**

required

number

**replies**

required

number

**quote**

Any of:

- [APITwitterStatus (recursive)](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-71-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-71-1)

_APITwitterStatus (recursive)_

Recursive reference — same shape as `APITwitterStatus`.

object

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**poll**

object

**choices**

required

Array<object>

object

**label**

required

string

**count**

required

number

**percentage**

required

number

**total\_votes**

required

number

**ends\_at**

required

string

**time\_left\_en**

required

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**media**

required

object

**external**

object

**type**

required

string

Allowed values: video

**url**

required

string

**thumbnail\_url**

string

**height**

number

**width**

number

**photos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

**videos**

Array<object>

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**all**

Array

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-72-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-72-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-72-2)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-72-3)

object

**id**

string

**format**

string

**type**

required

string

Allowed values: photo gif

**url**

required

string

**width**

required

number

**height**

required

number

**transcode\_url**

string

nullable

**altText**

string

object

**id**

string

**format**

string

**type**

required

string

Allowed values: video gif

**url**

required

string

**width**

required

number

**height**

required

number

**thumbnail\_url**

string

nullable

**transcode\_url**

string

nullable

**duration**

required

number

**filesize**

number

**formats**

required

Array<object>

object

**container**

string

Allowed values: mp4 webm m3u8

**codec**

string

Allowed values: h264 hevc vp9 av1

**bitrate**

number

**url**

required

string

**size**

number

**height**

number

**width**

number

**publisher**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

object

**id**

string

**format**

string

**type**

required

string

**url**

required

string

**width**

required

number

**height**

required

number

**mosaic**

object

**id**

string

**format**

string

**type**

required

string

Allowed values: mosaic\_photo

**url**

string

**width**

number

**height**

number

**formats**

required

object

**webp**

required

string

**jpeg**

required

string

**broadcast**

object

**url**

required

string

**width**

required

number

**height**

required

number

**state**

required

string

Allowed values: LIVE ENDED

**broadcaster**

required

object

**username**

required

string

**display\_name**

required

string

**id**

required

string

**stream**

object

**url**

required

string

**title**

required

string

**source**

required

string

**orientation**

required

string

Allowed values: landscape portrait

**broadcast\_id**

required

string

**media\_id**

required

string

**media\_key**

required

string

**is\_high\_latency**

required

boolean

**thumbnail**

required

object

**original**

required

object

**url**

required

string

**small**

object

**url**

required

string

**medium**

object

**url**

required

string

**large**

object

**url**

required

string

**x\_large**

object

**url**

required

string

**raw\_text**

required

object

**text**

required

string

**display\_text\_range**

required

Array<number>

\>= 2 items <= 2 items

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**lang**

required

string

nullable

**translation**

object

**text**

required

string

**source\_lang**

required

string

**source\_lang\_en**

required

string

**target\_lang**

required

string

**provider**

required

string

**possibly\_sensitive**

required

boolean

**replying\_to**

required

object

**screen\_name**

required

Handle or account id used in permalinks (@user on X).

string

**status**

required

Parent post id (X: snowflake; Bluesky: record key).

string

**url**

Permalink to the parent post when known.

string

**profile\_url**

Permalink to the parent author profile when known.

string

**display\_name**

Display name of the parent author when known.

string

**source**

required

string

nullable

**embed\_card**

required

string

Allowed values: tweet summary summary\_large\_image player

**provider**

required

string

Allowed values: twitter

**views**

number

nullable

**bookmarks**

number

nullable

**community**

object

**id**

required

string

**name**

required

string

**description**

required

string

**created\_at**

required

string

**search\_tags**

required

Array<string>

**is\_nsfw**

required

boolean

**topic**

required

string

nullable

**admin**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**creator**

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**join\_policy**

required

string

Allowed values: Open Closed

**invites\_policy**

required

string

Allowed values: MemberInvitesAllowed MemberInvitesDisabled

**is\_pinned**

required

boolean

**article**

object

**created\_at**

required

string

**modified\_at**

string

**id**

required

string

**title**

required

string

**preview\_text**

required

string

**cover\_media**

required

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-73-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-73-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-74-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-74-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-75-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-75-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**content**

required

object

**blocks**

Array<object>

default:

object

**key**

required

string

**data**

required

object

**_key_**

additional properties

nullable

**entityRanges**

required

Array<object>

object

**key**

required

number

**length**

required

number

**offset**

required

number

**inlineStyleRanges**

required

Array<object>

object

**length**

required

number

**offset**

required

number

**style**

required

string

**text**

required

string

**type**

required

string

**entityMap**

Array

default:

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-76-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-76-1)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-76-2)

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MARKDOWN

**mutability**

required

string

Allowed values: Mutable

**data**

required

object

**entityKey**

required

string

**markdown**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: MEDIA

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**entityKey**

required

string

**mediaItems**

required

Array<object>

object

**localMediaId**

required

string

**mediaCategory**

required

string

**mediaId**

required

string

object

**key**

required

string

**value**

required

object

**type**

required

string

Allowed values: TWEET

**mutability**

required

string

Allowed values: Immutable

**data**

required

object

**tweetId**

required

string

**media\_entities**

required

Array<object>

object

**id**

required

string

**media\_key**

required

string

**media\_id**

required

string

**media\_info**

required

Any of:

- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-77-0)
- [object](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-77-1)

object

**\_\_typename**

required

string

Allowed values: ApiImage

**original\_img\_height**

required

number

**original\_img\_width**

required

number

**original\_img\_url**

required

string

**color\_info**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

object

**\_\_typename**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-78-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-78-1)

string

Allowed values: ApiVideo

string

Allowed values: ApiGif

**type**

required

Any of:

- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-79-0)
- [string](https://docs.fxembed.com/api/twitter/operations/2statusid/#tab-panel-79-1)

string

Allowed values: video

string

Allowed values: animated\_gif

**id**

required

string

**id\_str**

required

string

**ext\_alt\_text**

required

string

nullable

**ext\_media\_color**

required

object

**palette**

required

Array<object>

object

**percentage**

required

number

**rgb**

required

object

**red**

required

number

**green**

required

number

**blue**

required

number

**media\_url**

required

string

**media\_url\_https**

required

string

**url**

required

string

**display\_url**

required

string

**expanded\_url**

required

string

**original\_info**

required

object

**height**

required

number

**width**

required

number

**sizes**

required

object

**original**

required

object

**h**

required

number

**resize**

required

string

Allowed values: fit

**w**

required

number

**video\_info**

required

object

**aspect\_ratio**

required

Array<number>

\>= 2 items <= 2 items

**duration\_millis**

required

number

**variants**

required

Array<object>

object

**bitrate**

required

number

**content\_type**

required

string

**url**

required

string

**is\_note\_tweet**

required

boolean

**community\_note**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**reposted\_by**

required

object

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

string

nullable

**url**

string

**card**

object

**url**

required

string

**title**

string

**description**

string

**domain**

string

**card\_name**

string

**image**

object

**width**

number

**height**

number

**url**

string

**alt**

string

object

**type**

required

Placeholder for an unavailable post (quote/thread).

string

Allowed values: tombstone

**provider**

required

string

Allowed values: twitter bluesky mastodon tiktok

**reason**

required

Why the post is unavailable

string

Allowed values: deleted suspended private blocked unavailable

**message**

required

string

**id**

string

**url**

string

**author**

object

**type**

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

string

**name**

string

**screen\_name**

string

**avatar\_url**

string

nullable

**banner\_url**

string

nullable

**description**

string

**raw\_description**

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

string

**url**

string

**protected**

boolean

**followers**

number

**following**

number

**statuses**

number

**media\_count**

number

**likes**

number

**joined**

string

**website**

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

**at\_uri**

string

**cid**

string

**author**

required

object

**type**

required

Discriminator: full user profile (API v2).

string

Allowed values: profile

**id**

required

string

**name**

required

string

**screen\_name**

required

string

**avatar\_url**

required

string

nullable

**banner\_url**

required

string

nullable

**description**

required

string

**raw\_description**

required

object

**text**

required

string

**facets**

required

Array<object>

object

**type**

required

Facet kind: e.g. url, mention, hashtag, bold, media, custom\_emoji (Mastodon custom emoji image)

string

**indices**

required

Start and end UTF-16 indices

Array<number>

\>= 2 items <= 2 items

**original**

string

**replacement**

string

**display**

string

**id**

string

**location**

required

string

**url**

required

string

**protected**

required

boolean

**followers**

required

number

**following**

required

number

**statuses**

required

number

**media\_count**

required

number

**likes**

required

number

**joined**

required

string

**website**

required

object

**url**

required

string

**display\_url**

required

string

**birthday**

object

**day**

number

**month**

number

**year**

number

**verification**

object

**verified**

required

boolean

**type**

required

string

nullable

Allowed values: organization government individual

**verified\_at**

string

nullable

**identity\_verified**

boolean

**verified\_by**

string

**about\_account**

object

**based\_in**

string

nullable

**location\_accurate**

boolean

**created\_country\_accurate**

boolean

nullable

**source**

string

nullable

**username\_changes**

object

**count**

required

number

**last\_changed\_at**

required

string

nullable

**profile\_embed**

boolean

##### Example

```
{
  "status": {
    "type": "status",
    "quote": {
      "type": "tombstone",
      "provider": "twitter",
      "reason": "deleted",
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      }
    },
    "author": {
      "type": "profile",
      "verification": {
        "type": "organization"
      }
    },
    "media": {
      "external": {
        "type": "video"
      },
      "photos": [
        {
          "type": "photo"
        }
      ],
      "videos": [
        {
          "type": "video",
          "formats": [
            {
              "container": "mp4",
              "codec": "h264"
            }
          ],
          "publisher": {
            "type": "profile",
            "verification": {
              "type": "organization"
            }
          }
        }
      ],
      "all": [
        {
          "type": "photo"
        }
      ],
      "mosaic": {
        "type": "mosaic_photo"
      },
      "broadcast": {
        "state": "LIVE",
        "orientation": "landscape"
      }
    },
    "embed_card": "tweet",
    "provider": "twitter",
    "community": {
      "admin": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "creator": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "join_policy": "Open",
      "invites_policy": "MemberInvitesAllowed"
    },
    "article": {
      "cover_media": {
        "media_info": {
          "__typename": "ApiImage"
        }
      },
      "content": {
        "blocks": [],
        "entityMap": []
      },
      "media_entities": [
        {
          "media_info": {
            "__typename": "ApiImage"
          }
        }
      ]
    }
  },
  "thread": [
    {
      "type": "status",
      "quote": {
        "type": "tombstone",
        "provider": "twitter",
        "reason": "deleted",
        "author": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        }
      },
      "author": {
        "type": "profile",
        "verification": {
          "type": "organization"
        }
      },
      "media": {
        "external": {
          "type": "video"
        },
        "photos": [
          {
            "type": "photo"
          }
        ],
        "videos": [
          {
            "type": "video",
            "formats": [
              {
                "container": "mp4",
                "codec": "h264"
              }
            ],
            "publisher": {
              "type": "profile",
              "verification": {
                "type": "organization"
              }
            }
          }
        ],
        "all": [
          {
            "type": "photo"
          }
        ],
        "mosaic": {
          "type": "mosaic_photo"
        },
        "broadcast": {
          "state": "LIVE",
          "orientation": "landscape"
        }
      },
      "embed_card": "tweet",
      "provider": "twitter",
      "community": {
        "admin": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "creator": {
          "type": "profile",
          "verification": {
            "type": "organization"
          }
        },
        "join_policy": "Open",
        "invites_policy": "MemberInvitesAllowed"
      },
      "article": {
        "cover_media": {
          "media_info": {
            "__typename": "ApiImage"
          }
        },
        "content": {
          "blocks": [],
          "entityMap": []
        },
        "media_entities": [
          {
            "media_info": {
              "__typename": "ApiImage"
            }
          }
        ]
      }
    }
  ],
  "author": {
    "type": "profile",
    "verification": {
      "type": "organization"
    }
  }
}
```

[Previous Overview](https://docs.fxembed.com/api/twitter/) [Next List reposters of a post](https://docs.fxembed.com/api/twitter/operations/2statusidreposts/)