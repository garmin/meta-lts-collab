FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

# Link Compress-Raw-Zlib to the system zlib instead of a vendored copy, this solves
# a bunch of CVEs due to the old vendored version. zlib is already in DEPENDS in main recipe
EXTRA_OEMAKE += "BUILD_ZLIB=False ZLIB_INCLUDE=${STAGING_INCDIR} ZLIB_LIB=${STAGING_LIBDIR}"

CVE_STATUS[CVE-2026-4176] = "not-applicable-config: we do not use the vendorered zlib"
CVE_CHECK_IGNORE += "CVE-2026-4176"

# Other backported fixes
SRC_URI += "file://CVE-2026-8376.patch file://CVE-2026-13221.patch "
