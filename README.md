# YourProj
Hey, I'm would life to create a muisc Manager to host my media. TBC for more inform on conplexilty 
  MP3 File Manager

Design Patterns Implemented

1. Strategy Pattern
Used for sorting MP3 files.
Classes:
- SortStrategy
 
 2. Builder Pattern
Used for constructing MP3 metadata objects.
Classes:
- MP3MetadataBuilder
 
 Are you in a Group?
 only me
– If so, who else is in your group?
nope big sad  
– Do you have your GitHub account set up?
yes
– Do you have a public repository for your Project?
Yes
– What is the link to your GitHub repository?
yes

– Do you have a “Hello World” program that compiles and runs?
yes in command line
– Where is the entry point to your project? (src/main/Main.java for
example)
src/main/Main.java 
                      Poxy Pattern
                    ┌──────────────────────────┐
                    │     PasswordManager      │
                    │       <<interface>>      │
                    │--------------------------│
                    │ + getPassword(account)   │
                    │ + addPassword(account,pw)│
                    └───────────▲──────────────┘
                                │
                ┌───────────────┴────────────────┐
                │                                   │
┌──────────────────────────┐        ┌──────────────────────────────┐
│   RealPasswordManager    │        │   PasswordManagerProxy       │
│   implements PasswordManager     │        │   implements PasswordManager     │
│----------------------------------│        │----------------------------------│
│ - storage : Map<String,String>   │        │ - realManager : PasswordManager  │
│ + getPassword(account)           │        │ - authenticated : boolean        │
│ + addPassword(account,pw)        │        │ + authenticate(masterPassword)   │
│   (actual password storage)      │        │ + getPassword(account)           │
└──────────────────────────┘        │ + addPassword(account,pw)                │
                                   │   (checks authentication first)          │
                                   └──────────────────────────────────────────┘
                        builder Pattern
                    ┌──────────────────────────┐
                   │        MP3File           │
                   │--------------------------│
                   │ - title : String         │
                   │ - artist : String        │
                   │ - album : String         │
                   │ - duration : int         │
                   │ - bitrate : int          │
                   │--------------------------│
                   │ + MP3File(builder)       │
                   └───────────▲──────────────┘
                               │
                   ┌───────────┴──────────────────┐
                   │        MP3FileBuilder         │
                   │-------------------------------│
                   │ + setTitle(String)            │
                   │ + setArtist(String)           │
                   │ + setAlbum(String)            │
                   │ + setDuration(int)            │
                   │ + setBitrate(int)             │
                   │ + build() : MP3File           │
                   └───────────────────────────────┘
                   strategy Pattern
                   ┌──────────────────────────┐
                   │      SortStrategy        │
                   │       <<interface>>      │
                   │--------------------------│
                   │ + sort(List<MP3File>)    │
                   └───────────▲──────────────┘
                               │
        ┌──────────────────────┼────────────────────────┐
        │                      │                        │
┌──────────────────┐  ┌──────────────────┐  ┌────────────────────┐
│ SortByTitle      │  │ SortByArtist     │  │ SortByDuration      │
│ implements       │  │ implements       │  │ implements           │
│ SortStrategy     │  │ SortStrategy     │  │ SortStrategy         │
└──────────────────┘  └──────────────────┘  └────────────────────┘

                   ┌──────────────────────────┐
                   │      MP3Sorter           │
                   │--------------------------│
                   │ - strategy : SortStrategy│
                   │ + setStrategy(strategy)  │
                   │ + sort(list)             │
                   └──────────────────────────┘
                        state pattern
                   ┌──────────────────────────┐
                   │        PlayerState       │
                   │       <<interface>>      │
                   │--------------------------│
                   │ + play()                 │
                   │ + pause()                │
                   │ + stop()                 │
                   └───────────▲──────────────┘
                               │
        ┌──────────────────────┼────────────────────────┐
        │                      │                        │
┌──────────────────┐  ┌──────────────────┐  ┌────────────────────┐
│ PlayingState     │  │ PausedState      │  │ StoppedState        │
│ implements       │  │ implements       │  │ implements           │
│ PlayerState      │  │ PlayerState      │  │ PlayerState          │
└──────────────────┘  └──────────────────┘  └────────────────────┘

                   ┌──────────────────────────┐
                   │        MP3Player         │
                   │--------------------------│
                   │ - state : PlayerState    │
                   │ + setState(state)        │
                   │ + play()                 │
                   │ + pause()                │
                   │ + stop()                 │
                   └──────────────────────────┘



