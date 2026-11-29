# Backend Reference Analysis

Struktur JSON diperiksa tanpa menyalin nilai kredensial.

[
  {
    "file": "endpoints_verified.json",
    "valid_json": true,
    "structure": {
      "keys": [
        "android_app_garena_beetalk_booyah",
        "artifact_note",
        "embedded_sdk_endpoints",
        "game_config_host_fields",
        "hardcoded_commands",
        "il2cpp_string_literals",
        "manifest_and_assets",
        "meta",
        "negative_findings"
      ],
      "children": {
        "meta": {
          "keys": [
            "generated",
            "method",
            "note",
            "scope"
          ],
          "children": {
            "generated": {
              "type": "str"
            },
            "scope": {
              "type": "str"
            },
            "method": {
              "type": "str"
            },
            "note": {
              "type": "str"
            }
          }
        },
        "game_config_host_fields": {
          "keys": [
            "entries",
            "file"
          ],
          "children": {
            "file": {
              "type": "str"
            },
            "entries": {
              "type": "array",
              "count": 18
            }
          }
        },
        "il2cpp_string_literals": {
          "keys": [
            "deeplink_share_store",
            "file",
            "game_version_api_cdn",
            "payment_shop_topup",
            "php_fragments",
            "static_media_cdn"
          ],
          "children": {
            "file": {
              "type": "str"
            },
            "game_version_api_cdn": {
              "type": "array",
              "count": 21
            },
            "deeplink_share_store": {
              "type": "array",
              "count": 13
            },
            "payment_shop_topup": {
              "type": "array",
              "count": 26
            },
            "static_media_cdn": {
              "type": "array",
              "count": 10
            },
            "php_fragments": {
              "type": "array",
              "count": 1
            }
          }
        },
        "android_app_garena_beetalk_booyah": {
          "keys": [
            "jadx_out/sources/com/beetalk/sdk/p.java",
            "jadx_out/sources/com/seagroup/gamesdk/MambetSdkLibrary.java",
            "jadx_out/sources/j/a/a.java",
            "jadx_out/sources/j/c/a/c/a/c.java",
            "jadx_out/sources/j/c/a/e/f/i.java",
            "jadx_out/sources/j/c/a/e/i/a.java"
          ],
          "children": {
            "jadx_out/sources/j/a/a.java": {
              "type": "array",
              "count": 6
            },
            "jadx_out/sources/j/c/a/c/a/c.java": {
              "type": "array",
              "count": 6
            },
            "jadx_out/sources/j/c/a/e/i/a.java": {
              "type": "array",
              "count": 1
            },
            "jadx_out/sources/j/c/a/e/f/i.java": {
              "type": "array",
              "count": 2
            },
            "jadx_out/sources/com/seagroup/gamesdk/MambetSdkLibrary.java": {
              "type": "array",
              "count": 6
            },
            "jadx_out/sources/com/beetalk/sdk/p.java": {
              "keys": [
                "api_paths",
                "hosts"
              ],
              "children": {
                "hosts": {
                  "type": "array",
                  "count": 11
                },
                "api_paths": {
                  "type": "array",
                  "count": 32
                }
              }
            }
          }
        },
        "embedded_sdk_endpoints": {
          "keys": [
            "appsflyer",
            "facebook_line_twitter_vk",
            "google_firebase_crashlytics"
          ],
          "children": {
            "appsflyer": {
              "type": "array",
              "count": 23
            },
            "google_firebase_crashlytics": {
              "type": "array",
              "count": 12
            },
            "facebook_line_twitter_vk": {
              "type": "array",
              "count": 21
            }
          }
        },
        "manifest_and_assets": {
          "keys": [
            "apktool/AndroidManifest.xml",
            "apktool/assets/google-services.json",
            "apktool/res/values/strings.xml"
          ],
          "children": {
            "apktool/AndroidManifest.xml": {
              "type": "array",
              "count": 1
            },
            "apktool/assets/google-services.json": {
              "keys": [
                "client_ids",
                "firebase_url",
                "storage_bucket"
              ],
              "children": {
                "firebase_url": {
                  "keys": [
                    "context",
                    "line",
                    "value"
                  ],
                  "children": {
                    "line": {
                      "type": "int"
                    },
                    "value": {
                      "type": "str"
                    },
                    "context": {
                      "type": "str"
                    }
                  }
                },
                "storage_bucket": {
                  "keys": [
                    "context",
                    "line",
                    "value"
                  ],
                  "children": {
                    "line": {
                      "type": "int"
                    },
                    "value": {
                      "type": "str"
                    },
                    "context": {
                      "type": "str"
                    }
                  }
                },
                "client_ids": {
                  "type": "array",
                  "count": 10
                }
              }
            },
            "apktool/res/values/strings.xml": {
              "type": "array",
              "count": 4
            }
          }
        },
        "hardcoded_commands": {
          "keys": [
            "bee-talk_gpns",
            "il2cpp_http_enum"
          ],
          "children": {
            "bee-talk_gpns": {
              "keys": [
                "context",
                "entries",
                "file"
              ],
              "children": {
                "file": {
                  "type": "str"
                },
                "context": {
                  "type": "str"
                },
                "entries": {
                  "type": "array",
                  "count": 10
                }
              }
            },
            "il2cpp_http_enum": {
              "keys": [
                "enum",
                "file",
                "lines",
                "representative",
                "total_commands"
              ],
              "children": {
                "file": {
                  "type": "str"
                },
                "enum": {
                  "type": "str"
                },
                "lines": {
                  "type": "str"
                },
                "total_commands": {
                  "type": "int"
                },
                "representative": {
                  "type": "array",
                  "count": 12
                }
              }
            }
          }
        },
        "negative_findings": {
          "type": "array",
          "count": 4
        },
        "artifact_note": {
          "keys": [
            "native_decompiled_by_lib",
            "native_game_endpoints"
          ],
          "children": {
            "native_decompiled_by_lib": {
              "type": "str"
            },
            "native_game_endpoints": {
              "type": "int"
            }
          }
        }
      }
    }
  },
  {
    "file": "endpoints.json",
    "valid_json": true,
    "structure": {
      "keys": [
        "counts",
        "hosts_from_gameconfig",
        "http_commands",
        "related_enums",
        "source",
        "url_like_string_literals"
      ],
      "children": {
        "source": {
          "keys": [
            "artifacts",
            "package",
            "scripting_runtime",
            "unity",
            "version",
            "versionCode",
            "xapk"
          ],
          "children": {
            "xapk": {
              "type": "str"
            },
            "version": {
              "type": "str"
            },
            "versionCode": {
              "type": "str"
            },
            "package": {
              "type": "str"
            },
            "unity": {
              "type": "str"
            },
            "scripting_runtime": {
              "type": "str"
            },
            "artifacts": {
              "keys": [
                "detail_file",
                "dump_cs",
                "stringliteral_json"
              ],
              "children": {
                "dump_cs": {
                  "type": "str"
                },
                "stringliteral_json": {
                  "type": "str"
                },
                "detail_file": {
                  "type": "str"
                }
              }
            }
          }
        },
        "counts": {
          "keys": [
            "gameconfig_string_fields",
            "http_commands",
            "url_like_string_literals"
          ],
          "children": {
            "http_commands": {
              "type": "int"
            },
            "url_like_string_literals": {
              "type": "int"
            },
            "gameconfig_string_fields": {
              "type": "int"
            }
          }
        },
        "hosts_from_gameconfig": {
          "type": "array",
          "count": 131
        },
        "http_commands": {
          "type": "array",
          "count": 698
        },
        "related_enums": {
          "keys": [
            "EHttpDataType",
            "HttpErrorCode",
            "LoadingType",
            "ThreadPriority"
          ],
          "children": {
            "ThreadPriority": {
              "type": "array",
              "count": 5
            },
            "HttpErrorCode": {
              "type": "array",
              "count": 9
            },
            "EHttpDataType": {
              "type": "array",
              "count": 3
            },
            "LoadingType": {
              "type": "array",
              "count": 3
            }
          }
        },
        "url_like_string_literals": {
          "type": "array",
          "count": 138
        }
      }
    }
  },
  {
    "file": "endpoints_all.json",
    "valid_json": true,
    "structure": {
      "keys": [
        "counts",
        "game_http",
        "meta",
        "misc_endpoints",
        "native_endpoint_findings",
        "notes",
        "sdk_endpoint_patterns_from_jadx",
        "verified_source_findings"
      ],
      "children": {
        "meta": {
          "keys": [
            "generated",
            "note",
            "package",
            "source_xapk",
            "unity",
            "version",
            "versionCode"
          ],
          "children": {
            "generated": {
              "type": "str"
            },
            "note": {
              "type": "str"
            },
            "source_xapk": {
              "type": "str"
            },
            "version": {
              "type": "str"
            },
            "versionCode": {
              "type": "str"
            },
            "package": {
              "type": "str"
            },
            "unity": {
              "type": "str"
            }
          }
        },
        "counts": {
          "keys": [
            "http_commands",
            "il2cpp_url_like_literals",
            "jadx_endpoint_patterns",
            "native_endpoint_findings",
            "request_method_cmd_candidates",
            "verified_appsflyer",
            "verified_facebook_line_twitter_vk",
            "verified_google_firebase",
            "verified_java_hosts"
          ],
          "children": {
            "http_commands": {
              "type": "int"
            },
            "request_method_cmd_candidates": {
              "type": "int"
            },
            "il2cpp_url_like_literals": {
              "type": "int"
            },
            "jadx_endpoint_patterns": {
              "type": "int"
            },
            "native_endpoint_findings": {
              "type": "int"
            },
            "verified_java_hosts": {
              "type": "int"
            },
            "verified_appsflyer": {
              "type": "int"
            },
            "verified_google_firebase": {
              "type": "int"
            },
            "verified_facebook_line_twitter_vk": {
              "type": "int"
            }
          }
        },
        "game_http": {
          "keys": [
            "commands",
            "host_selector_fields",
            "known_requests",
            "related_enums",
            "request_method_cmd_candidates",
            "string_literals",
            "transport"
          ],
          "children": {
            "transport": {
              "keys": [
                "body_before_encrypt",
                "cipher",
                "encrypt_flag",
                "iv_hex",
                "key_hex",
                "padding",
                "references",
                "wire_format"
              ],
              "children": {
                "cipher": {
                  "type": "str"
                },
                "padding": {
                  "type": "str"
                },
                "key_hex": {
                  "type": "str"
                },
                "iv_hex": {
                  "type": "str"
                },
                "body_before_encrypt": {
                  "type": "array",
                  "count": 2
                },
                "wire_format": {
                  "type": "str"
                },
                "encrypt_flag": {
                  "type": "str"
                },
                "references": {
                  "keys": [
                    "GameFacade.SendServerRequest<TRes>",
                    "HttpManager.Encrypt",
                    "HttpManager.Init",
                    "HttpManager.RequestPost<T>",
                    "detail_file"
                  ],
                  "children": {
                    "HttpManager.Init": {
                      "type": "str"
                    },
                    "HttpManager.Encrypt": {
                      "type": "str"
                    },
                    "HttpManager.RequestPost<T>": {
                      "type": "str"
                    },
                    "GameFacade.SendServerRequest<TRes>": {
                      "type": "str"
                    },
                    "detail_file": {
                      "type": "str"
                    }
                  }
                }
              }
            },
            "host_selector_fields": {
              "type": "array",
              "count": 131
            },
            "known_requests": {
              "type": "array",
              "count": 2
            },
            "commands": {
              "type": "array",
              "count": 698
            },
            "related_enums": {
              "keys": [
                "EHttpDataType",
                "HttpErrorCode",
                "LoadingType",
                "ThreadPriority"
              ],
              "children": {
                "ThreadPriority": {
                  "type": "array",
                  "count": 5
                },
                "HttpErrorCode": {
                  "type": "array",
                  "count": 9
                },
                "EHttpDataType": {
                  "type": "array",
                  "count": 3
                },
                "LoadingType": {
                  "type": "array",
                  "count": 3
                }
              }
            },
            "request_method_cmd_candidates": {
              "type": "array",
              "count": 371
            },
            "string_literals": {
              "type": "array",
              "count": 138
            }
          }
        },
        "sdk_endpoint_patterns_from_jadx": {
          "type": "array",
          "count": 62
        },
        "misc_endpoints": {
          "type": "array",
          "count": 3
        },
        "native_endpoint_findings": {
          "type": "array",
          "count": 0
        },
        "notes": {
          "type": "array",
          "count": 6
        },
        "verified_source_findings": {
          "keys": [
            "android_app_garena_beetalk_booyah",
            "artifact_note",
            "embedded_sdk_endpoints",
            "game_config_host_fields",
            "hardcoded_commands",
            "il2cpp_string_literals",
            "manifest_and_assets",
            "meta",
            "negative_findings"
          ],
          "children": {
            "meta": {
              "keys": [
                "generated",
                "method",
                "note",
                "scope"
              ],
              "children": {
                "generated": {
                  "type": "str"
                },
                "scope": {
                  "type": "str"
                },
                "method": {
                  "type": "str"
                },
                "note": {
                  "type": "str"
                }
              }
            },
            "game_config_host_fields": {
              "keys": [
                "entries",
                "file"
              ],
              "children": {
                "file": {
                  "type": "str"
                },
                "entries": {
                  "type": "array",
                  "count": 18
                }
              }
            },
            "il2cpp_string_literals": {
              "keys": [
                "deeplink_share_store",
                "file",
                "game_version_api_cdn",
                "payment_shop_topup",
                "php_fragments",
                "static_media_cdn"
              ],
              "children": {
                "file": {
                  "type": "str"
                },
                "game_version_api_cdn": {
                  "type": "array",
                  "count": 21
                },
                "deeplink_share_store": {
                  "type": "array",
                  "count": 13
                },
                "payment_shop_topup": {
                  "type": "array",
                  "count": 26
                },
                "static_media_cdn": {
                  "type": "array",
                  "count": 10
                },
                "php_fragments": {
                  "type": "array",
                  "count": 1
                }
              }
            },
            "android_app_garena_beetalk_booyah": {
              "keys": [
                "jadx_out/sources/com/beetalk/sdk/p.java",
                "jadx_out/sources/com/seagroup/gamesdk/MambetSdkLibrary.java",
                "jadx_out/sources/j/a/a.java",
                "jadx_out/sources/j/c/a/c/a/c.java",
                "jadx_out/sources/j/c/a/e/f/i.java",
                "jadx_out/sources/j/c/a/e/i/a.java"
              ],
              "children": {
                "jadx_out/sources/j/a/a.java": {
                  "type": "array",
                  "count": 6
                },
                "jadx_out/sources/j/c/a/c/a/c.java": {
                  "type": "array",
                  "count": 6
                },
                "jadx_out/sources/j/c/a/e/i/a.java": {
                  "type": "array",
                  "count": 1
                },
                "jadx_out/sources/j/c/a/e/f/i.java": {
                  "type": "array",
                  "count": 2
                },
                "jadx_out/sources/com/seagroup/gamesdk/MambetSdkLibrary.java": {
                  "type": "array",
                  "count": 6
                },
                "jadx_out/sources/com/beetalk/sdk/p.java": {
                  "keys": [
                    "api_paths",
                    "hosts"
                  ],
                  "children": {
                    "hosts": {
                      "type": "array",
                      "count": 11
                    },
                    "api_paths": {
                      "type": "array",
                      "count": 32
                    }
                  }
                }
              }
            },
            "embedded_sdk_endpoints": {
              "keys": [
                "appsflyer",
                "facebook_line_twitter_vk",
                "google_firebase_crashlytics"
              ],
              "children": {
                "appsflyer": {
                  "type": "array",
                  "count": 23
                },
                "google_firebase_crashlytics": {
                  "type": "array",
                  "count": 12
                },
                "facebook_line_twitter_vk": {
                  "type": "array",
                  "count": 21
                }
              }
            },
            "manifest_and_assets": {
              "keys": [
                "apktool/AndroidManifest.xml",
                "apktool/assets/google-services.json",
                "apktool/res/values/strings.xml"
              ],
              "children": {
                "apktool/AndroidManifest.xml": {
                  "type": "array",
                  "count": 1
                },
                "apktool/assets/google-services.json": {
                  "keys": [
                    "client_ids",
                    "firebase_url",
                    "storage_bucket"
                  ],
                  "children": {
                    "firebase_url": {
                      "keys": [
                        "context",
                        "line",
                        "value"
                      ],
                      "children": {
                        "line": {
                          "type": "int"
                        },
                        "value": {
                          "type": "str"
                        },
                        "context": {
                          "type": "str"
                        }
                      }
                    },
                    "storage_bucket": {
                      "keys": [
                        "context",
                        "line",
                        "value"
                      ],
                      "children": {
                        "line": {
                          "type": "int"
                        },
                        "value": {
                          "type": "str"
                        },
                        "context": {
                          "type": "str"
                        }
                      }
                    },
                    "client_ids": {
                      "type": "array",
                      "count": 10
                    }
                  }
                },
                "apktool/res/values/strings.xml": {
                  "type": "array",
                  "count": 4
                }
              }
            },
            "hardcoded_commands": {
              "keys": [
                "bee-talk_gpns",
                "il2cpp_http_enum"
              ],
              "children": {
                "bee-talk_gpns": {
                  "keys": [
                    "context",
                    "entries",
                    "file"
                  ],
                  "children": {
                    "file": {
                      "type": "str"
                    },
                    "context": {
                      "type": "str"
                    },
                    "entries": {
                      "type": "array",
                      "count": 10
                    }
                  }
                },
                "il2cpp_http_enum": {
                  "keys": [
                    "enum",
                    "file",
                    "lines",
                    "representative",
                    "total_commands"
                  ],
                  "children": {
                    "file": {
                      "type": "str"
                    },
                    "enum": {
                      "type": "str"
                    },
                    "lines": {
                      "type": "str"
                    },
                    "total_commands": {
                      "type": "int"
                    },
                    "representative": {
                      "type": "array",
                      "count": 12
                    }
                  }
                }
              }
            },
            "negative_findings": {
              "type": "array",
              "count": 4
            },
            "artifact_note": {
              "keys": [
                "native_decompiled_by_lib",
                "native_game_endpoints"
              ],
              "children": {
                "native_decompiled_by_lib": {
                  "type": "str"
                },
                "native_game_endpoints": {
                  "type": "int"
                }
              }
            }
          }
        }
      }
    }
  }
]