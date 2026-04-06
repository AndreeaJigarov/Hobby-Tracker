import { HubDto as BaseHubDto } from '../../api/model/hubDto';

export interface HubDto extends BaseHubDto {
  isMember?: boolean; // membership flag
}
