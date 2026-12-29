int repeatedStringMatch(char* a, char* b) {
    if(strstr(a,b))return 1;
    int c=1;
    int l=strlen(a)+strlen(b);
    char *sb=malloc(l+strlen(a)+1);
    if(!sb)return -1;
    sb[0]='\0';
    int ans=-1;
    while(strlen(sb)<l){
        strcat(sb,a);
        if(strstr(sb,b)){
            ans=c;
            break;
        }
        c++;
    }
    free(sb);
    return ans;
}